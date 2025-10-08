package im2;

import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import d80.f2;
import dl.ha;
import dz0.qa;
import e80.x0;
import e80.y0;
import f12.a1;
import java.io.IOException;
import java.net.URI;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import wq4.bb2;
import wq4.bd5;
import wq4.h24;
import wq4.my0;
import wq4.q04;
import wq4.v04;
import wq4.v64;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class e0 {

    /* renamed from: d */
    public static int f270959d;

    /* renamed from: a */
    public static final e0 f270956a = new e0();

    /* renamed from: b */
    public static final pj0.o f270957b = new pj0.o(new qj0.g(new qj0.b(100, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "finderUploadImage"));

    /* renamed from: c */
    public static final km2.c f270958c = new km2.c();

    /* renamed from: e */
    public static final HashSet f270960e = new HashSet();

    /* renamed from: f */
    public static final HashSet f270961f = new HashSet();

    /* renamed from: g */
    public static final int f270962g = (int) a3.f181960a.getResources().getDimension(R.dimen.a7n);

    public void a(u0 u0Var) {
        ah0.v.V(new s(u0Var));
    }

    public final FinderObjectDesc b(String tag, FinderObjectDesc objectDesc, FinderObject feedObject, FinderItem finderItem) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(objectDesc, "objectDesc");
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        if (feedObject.getRefObjectId() != 0) {
            return objectDesc;
        }
        LinkedList<FinderMedia> media = objectDesc.getMedia();
        kotlin.jvm.internal.o.f(media, "getMedia(...)");
        for (FinderMedia finderMedia : media) {
            String strA = z2.a(finderMedia.getUrl());
            kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
            q04 q04VarMediaExt = finderItem.mediaExt(strA);
            if (q04VarMediaExt != null) {
                r0.f271021a.a(finderMedia, q04VarMediaExt);
                if (finderMedia.getMediaType() == 4) {
                    finderMedia.setVideo_type(q04VarMediaExt.getInteger(50));
                    finderMedia.setDynamic_range_type(q04VarMediaExt.getInteger(49));
                    if (finderMedia.getVideoDuration() <= 0 || finderMedia.getVideoDuration() > 2000) {
                        y0 y0Var = (y0) bv4.n0.c(y0.class);
                        String string = q04VarMediaExt.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        x0 x0VarAa = ((f2) y0Var).aa(string);
                        finderMedia.setVideoDuration((x0VarAa != null ? (int) x0VarAa.f219713d : 0) / 1000);
                        if (finderMedia.getVideoDuration() <= 0 || finderMedia.getVideoDuration() > 2000) {
                            m2.e(tag, "NetSceneFinderPost videoDuration invalid:" + q04VarMediaExt.getInteger(3), null);
                            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                        }
                    }
                }
            }
        }
        return objectDesc;
    }

    public void c() {
        f270958c.b(null);
    }

    public final void d(com.tencent.mm.plugin.vlog.model.z result, FinderItem finderObj) {
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        if (((Number) a20.f118939a.i0().p()).intValue() == 5) {
            result.f165722b = false;
            result.f165721a = false;
        }
        if (result.f165722b || result.f165721a) {
            return;
        }
        finderObj.setPostFailedAndNotRetry(0);
        dl2.t.f214868a.l(finderObj);
    }

    public final q04 e(String filePath, String thumbUrl) throws Throwable {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(thumbUrl, "thumbUrl");
        m2.j("LogPost.FinderPostManager", "gen img media url %s, thumbUrl %s", filePath, thumbUrl);
        q04 q04Var = new q04();
        q04Var.set(2, 2);
        if (Exif.fromFile(filePath).getOrientationInDegree() != 0) {
            j9 j9Var = j9.f96800a;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(j9.f96809j);
            char[] cArr = z2.f182641a;
            sb6.append(z2.b(filePath.getBytes()));
            sb6.append('_');
            sb6.append(w6.m(filePath));
            sb6.append("_rotated");
            String string = sb6.toString();
            if (w6.k(string)) {
                filePath = string;
            }
        }
        q04Var.set(0, filePath);
        q04Var.set(1, thumbUrl);
        q04Var.set(25, thumbUrl);
        q04Var.set(9, z2.a(q04Var.getString(0)));
        q04Var.set(46, j42.k.k(q04Var.getString(1)));
        String string2 = q04Var.getString(0);
        if (string2 == null) {
            string2 = "";
        }
        Point pointH = h(string2);
        q04Var.set(4, Float.valueOf(pointH.x));
        q04Var.set(5, Float.valueOf(pointH.y));
        q04Var.set(10, 1);
        q04Var.set(13, Boolean.FALSE);
        return q04Var;
    }

    public final q04 f(String filePath, String thumbUrl, h24 h24Var, String coverUrl, String fullCoverUrl, bd5 bd5Var) throws IOException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(thumbUrl, "thumbUrl");
        kotlin.jvm.internal.o.g(coverUrl, "coverUrl");
        kotlin.jvm.internal.o.g(fullCoverUrl, "fullCoverUrl");
        m2.j("LogPost.FinderPostManager", "gen video media url %s, thumbUrl %s", filePath, thumbUrl);
        q04 q04Var = new q04();
        q04Var.set(2, 4);
        q04Var.set(0, filePath);
        q04Var.set(1, thumbUrl);
        char[] cArr = z2.f182641a;
        q04Var.set(9, z2.b(filePath.getBytes()));
        q04Var.set(46, j42.k.k(thumbUrl));
        q04Var.set(7, Integer.valueOf((int) w6.l(filePath)));
        q04Var.set(16, coverUrl);
        q04Var.set(41, fullCoverUrl);
        com.tencent.mm.plugin.sight.base.b bVarE = j42.k.e(filePath);
        if (bVarE != null) {
            q04Var.set(4, Float.valueOf(bVarE.f152632c));
            q04Var.set(5, Float.valueOf(bVarE.f152633d));
            q04Var.set(8, Integer.valueOf(bVarE.f152631b));
            q04Var.set(3, Integer.valueOf(bVarE.a()));
            if (h24Var == null || h24Var.getInteger(3) <= 0) {
                q04Var.set(24, Long.valueOf(bVarE.f152630a));
            } else {
                q04Var.set(3, Integer.valueOf(h24Var.getInteger(3) / 1000));
                q04Var.set(24, Long.valueOf(h24Var.getInteger(3)));
            }
        }
        q04Var.set(10, 1);
        if (h24Var == null) {
            q04Var.set(13, Boolean.FALSE);
        } else {
            q04Var.set(13, Boolean.TRUE);
            q04Var.set(4, Float.valueOf(h24Var.getInteger(4)));
            q04Var.set(5, Float.valueOf(h24Var.getInteger(5)));
            q04Var.set(14, h24Var);
        }
        q04Var.set(52, bd5Var);
        return q04Var;
    }

    public final Point h(String filePath) throws Throwable {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        Point point = new Point();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        com.tencent.mm.sdk.platformtools.x.F(filePath, options);
        point.x = options.outWidth;
        point.y = options.outHeight;
        if (Exif.fromFile(filePath).getOrientationInDegree() % 180 != 0) {
            int i16 = point.y;
            point.y = point.x;
            point.x = i16;
        }
        return point;
    }

    public final bb2 i(Bundle bundle) {
        bb2 bb2Var;
        byte[] byteArray;
        byte[] byteArray2;
        if (bundle == null || (byteArray2 = bundle.getByteArray("MEDIA_EXTRA_MUSIC")) == null) {
            bb2Var = null;
        } else {
            v64 v64Var = new v64();
            try {
                v64Var.parseFrom(byteArray2);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
                v64Var = null;
            }
            if (v64Var == null) {
                bb2Var = null;
            } else {
                bb2Var = new bb2();
                bb2Var.set(0, v64Var.f412300v >= 1 ? ah0.v.t(v64Var.f412301w) : String.valueOf(v64Var.f412285d));
                bb2Var.set(11, Integer.valueOf(v64Var.f412300v));
                bb2Var.set(1, v64Var.f412293o);
                bb2Var.set(2, v64Var.f412290i);
                LinkedList linkedList = v64Var.f412291m;
                bb2Var.set(3, linkedList != null ? (String) ph5.n0.X(linkedList) : null);
                bb2Var.set(5, v64Var.f412288g);
            }
            StringBuilder sb6 = new StringBuilder("post with extra music sid: ");
            sb6.append(v64Var != null ? Integer.valueOf(v64Var.f412285d) : null);
            m2.j("LogPost.FinderPostManager", sb6.toString(), null);
        }
        if (bundle != null && (byteArray = bundle.getByteArray("ORIGIN_MUSIC_INFO")) != null) {
            bb2Var = new bb2();
            try {
                bb2Var.parseFrom(byteArray);
            } catch (Exception e17) {
                m2.m("safeParser", "", e17);
                bb2Var = null;
            }
            StringBuilder sb7 = new StringBuilder("post with origin music sid: ");
            sb7.append(bb2Var != null ? bb2Var.getString(12) : null);
            m2.j("LogPost.FinderPostManager", sb7.toString(), null);
        }
        StringBuilder sb8 = new StringBuilder("[getMusicInfo] name:");
        sb8.append(bb2Var != null ? bb2Var.getString(2) : null);
        sb8.append(" doc_type:");
        sb8.append(bb2Var != null ? Integer.valueOf(bb2Var.getInteger(11)) : null);
        sb8.append(" docId:");
        sb8.append(bb2Var != null ? bb2Var.getString(0) : null);
        sb8.append(" song_id:");
        sb8.append(bb2Var != null ? bb2Var.getString(12) : null);
        sb8.append(" mediaStreamingUrl:");
        sb8.append(bb2Var != null ? bb2Var.getString(5) : null);
        m2.j("LogPost.FinderPostManager", sb8.toString(), null);
        return bb2Var;
    }

    public final long j(FinderItem finderItem) {
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        FinderObject feedObject = finderItem.getFeedObject();
        long j16 = feedObject.getShowOriginal() ? 1L : 0L;
        zd2 object_extend = feedObject.getObject_extend();
        return ((object_extend != null ? object_extend.getInteger(2) : 0) & 4) > 0 ? j16 | 2 : j16;
    }

    public final int k(FinderItem finderItem) {
        my0 fromApp;
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        FinderObjectDesc objectDesc = finderItem.getFeedObject().getObjectDesc();
        if (9 == ((objectDesc == null || (fromApp = objectDesc.getFromApp()) == null) ? 0 : fromApp.getInteger(6))) {
            return 2;
        }
        FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
        int enterScene = finderFeedReportObject != null ? finderFeedReportObject.getEnterScene() : 0;
        FinderFeedReportObject finderFeedReportObject2 = finderItem.field_reportObject;
        if ((finderFeedReportObject2 != null ? finderFeedReportObject2.getBusinessType() : 0) == 1) {
            if (enterScene != 38 && enterScene != 43 && enterScene != 44) {
                return 4;
            }
        } else {
            if (enterScene == 13) {
                return 3;
            }
            if (enterScene != 16) {
                return (enterScene == 60 || enterScene == 61) ? 6 : 0;
            }
        }
        return 1;
    }

    public final boolean l(v04 postInfo) {
        kotlin.jvm.internal.o.g(postInfo, "postInfo");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        m2.j("LogPost.FinderPostManager", "[isDraftToManyTry] tryCount:" + postInfo + ".tryCount, configMax:5", null);
        return postInfo.getInteger(1) > 5;
    }

    public final boolean m(v04 postInfo) {
        kotlin.jvm.internal.o.g(postInfo, "postInfo");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        m2.j("LogPost.FinderPostManager", "[isToManyTry] tryCount:" + postInfo.getInteger(1) + ", configMax:5", null);
        return postInfo.getInteger(1) > 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.o n(int r4, int r5, int r6) {
        /*
            r3 = this;
            float r5 = (float) r5
            r0 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 * r0
            float r4 = (float) r4
            float r5 = r5 / r4
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            r5 = 1068149419(0x3faaaaab, float:1.3333334)
            int r1 = im2.e0.f270962g
            if (r4 > 0) goto L1e
            r2 = 1
            if (r6 == r2) goto L1e
            if (r6 != 0) goto L1b
            if (r4 != 0) goto L17
            goto L18
        L17:
            r2 = 0
        L18:
            if (r2 == 0) goto L1b
            goto L1e
        L1b:
            float r4 = (float) r1
            float r4 = r4 * r0
            goto L20
        L1e:
            float r4 = (float) r1
            float r4 = r4 * r5
        L20:
            oh5.o r5 = new oh5.o
            android.widget.ImageView$ScaleType r6 = android.widget.ImageView.ScaleType.CENTER_CROP
            int r6 = r6.ordinal()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            int r4 = (int) r4
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.<init>(r6, r0, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: im2.e0.n(int, int, int):oh5.o");
    }

    /* JADX WARN: Removed duplicated region for block: B:316:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x04db A[LOOP:3: B:329:0x04a5->B:346:0x04db, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:433:0x04df A[EDGE_INSN: B:433:0x04df->B:348:0x04df BREAK  A[LOOP:3: B:329:0x04a5->B:346:0x04db], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(com.tencent.mm.plugin.finder.storage.FinderItem r57, com.tencent.mm.protocal.protobuf.FinderObject r58, java.lang.String r59, int r60) {
        /*
            Method dump skipped, instructions count: 1979
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: im2.e0.o(com.tencent.mm.plugin.finder.storage.FinderItem, com.tencent.mm.protocal.protobuf.FinderObject, java.lang.String, int):void");
    }

    public final String p(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String query = new URI(str).getQuery();
            kotlin.jvm.internal.o.f(query, "getQuery(...)");
            List listB0 = wk5.n0.b0(query, new String[]{"&"}, false, 0, 6, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = listB0.iterator();
            while (it.hasNext()) {
                List listB02 = wk5.n0.b0((String) it.next(), new String[]{"="}, false, 0, 6, null);
                if (listB02.size() == 2) {
                    linkedHashMap.put(listB02.get(0), listB02.get(1));
                }
            }
            return (String) linkedHashMap.get("encfilekey");
        } catch (Throwable th6) {
            m2.j("LogPost.FinderPostManager", "parseEncfilekey e:" + th6, null);
            return null;
        }
    }

    public void q(Object feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        if (feed instanceof FinderItem) {
            StringBuilder sb6 = new StringBuilder("Finder.PostLog repost ");
            FinderItem finderItem = (FinderItem) feed;
            sb6.append(finderItem.getLocalId());
            m2.j("LogPost.FinderPostManager", sb6.toString(), null);
            FinderItem finderItemF = dl2.t.f214868a.f(finderItem.getLocalId());
            if (finderItemF != null) {
                finderItem = finderItemF;
            }
            hk2.b bVar = hk2.b.f262407a;
            hk2.d dVar = hk2.c.f262408a;
            hk2.b.d(bVar, hk2.c.f262409b, finderItem, 0, 0, 12, null);
            finderItem.setPostWaiting();
            v04 postInfo = finderItem.getPostInfo();
            postInfo.set(1, 0);
            postInfo.set(4, 0);
            if (postInfo.getInteger(2) == 2) {
                postInfo.set(2, 0);
            }
            Iterator<T> it = finderItem.getMediaList().iterator();
            while (it.hasNext()) {
                h24 h24Var = (h24) ((q04) it.next()).getCustom(14);
                if (h24Var != null) {
                    h24Var.set(7, 0);
                }
            }
            FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
            if (finderFeedReportObject != null) {
                finderFeedReportObject.setClickRepostCount(finderFeedReportObject.getClickRepostCount() + 1);
                j42.j0.b(finderFeedReportObject, "clickRepost");
            }
            if (finderItem.isMvFeed()) {
                Iterator<T> it5 = finderItem.getClipListExt().iterator();
                while (it5.hasNext()) {
                    Iterator<T> it6 = ((FinderItem) it5.next()).getMediaList().iterator();
                    while (it6.hasNext()) {
                        h24 h24Var2 = (h24) ((q04) it6.next()).getCustom(14);
                        if (h24Var2 != null) {
                            h24Var2.set(7, 0);
                        }
                    }
                }
                dl2.t.f214868a.n(finderItem);
            } else {
                dl2.t.f214868a.l(finderItem);
            }
            c();
            boolean zIsLongVideo = finderItem.isLongVideo();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.B(1253L, 15L, 1L);
            if (zIsLongVideo) {
                if ((1253 == 1253 ? 1523L : 0L) > 0) {
                    g0Var.B(1253 == 1253 ? 1523L : 0L, 15L, 1L);
                }
            }
            boolean zIsLongVideo2 = finderItem.isLongVideo();
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.B(1253L, 42L, 1L);
            if (zIsLongVideo2) {
                g0Var2.B(1523L, 42L, 1L);
            }
            if (finderItem.isLongVideo()) {
                g0Var2.B(1253L, 53L, 1L);
                g0Var2.B(1523L, 53L, 1L);
            }
            FeedPostProgressEvent feedPostProgressEvent = new FeedPostProgressEvent();
            long localId = finderItem.getLocalId();
            ha haVar = feedPostProgressEvent.f51597g;
            haVar.f213014a = localId;
            haVar.f213015b = finderItem.getPostInfo().getInteger(4);
            feedPostProgressEvent.e();
        }
    }

    public void r(u0 u0Var) {
        ah0.v.V(new b0(u0Var));
    }

    public final void s(String nickName, String eventName, di5.l callback) {
        kotlin.jvm.internal.o.g(nickName, "nickName");
        kotlin.jvm.internal.o.g(eventName, "eventName");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (nickName.length() > 0) {
            if (eventName.length() > 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1253L, 70L, 1L);
                new g32.m2(nickName, eventName, null, null, null, 28, null).j().K(new c0(callback));
                return;
            }
        }
        callback.invoke(null);
        m2.j("LogPost.FinderPostManager", "nickName or eventName is Empty", null);
    }

    public final v04 t(e30 draftItem) {
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        v04 postInfo = draftItem.getPostInfo();
        postInfo.set(1, Integer.valueOf(postInfo.getInteger(1) + 1));
        draftItem.y0().setPostInfo(postInfo);
        dl2.n.f214857a.b(draftItem);
        m2.j("LogPost.FinderPostManager", "[updateDraftTryCount] tryCount:" + postInfo.getInteger(1), null);
        return postInfo;
    }

    public final v04 u(FinderItem feedObject) {
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        v04 postInfo = feedObject.getPostInfo();
        postInfo.set(1, Integer.valueOf(postInfo.getInteger(1) + 1));
        feedObject.setPostInfo(postInfo);
        dl2.t.f214868a.l(feedObject);
        m2.j("LogPost.FinderPostManager", "[updateTryCount] tryCount:" + postInfo.getInteger(1), null);
        return postInfo;
    }

    public void v(String path, String userName, Object callback) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(callback, "callback");
        ((a1) ((qa) bv4.n0.c(qa.class))).getClass();
        f270957b.b(new l0(path, userName), (pj0.p) callback);
    }
}
