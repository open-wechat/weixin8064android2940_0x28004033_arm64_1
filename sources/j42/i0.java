package j42;

import b32.s1;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.oj;
import com.tencent.rtmp.TXLiveConstants;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import nt0.w1;
import ph5.o1;
import sf2.j5;
import wq4.af2;
import wq4.ar4;
import wq4.ay0;
import wq4.g81;
import wq4.jp1;
import wq4.vf2;
import wq4.yw0;
import wq4.zc2;
import wq4.zd2;
import x52.nl;

/* loaded from: classes2.dex */
public abstract class i0 {

    /* renamed from: a */
    public static final oh5.g f276623a = oh5.h.a(h0.f276622d);

    /* renamed from: b */
    public static final Set f276624b = o1.a(Integer.valueOf(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED));

    public static final boolean A(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        int mediaType = objectDesc != null ? objectDesc.getMediaType() : 0;
        if (mediaType == 9) {
            return true;
        }
        m2.s("FinderExt", "isLive return for invalid mediaType:" + mediaType, null);
        return false;
    }

    public static final boolean B(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        return (finderObject.getAdFlag() & 128) > 0;
    }

    public static final boolean C(FinderObject finderObject) {
        String username;
        k12.b bVar = k12.b.f285577e;
        if (finderObject == null || (username = finderObject.getUsername()) == null) {
            username = "";
        }
        return bVar.H1(username) || D(finderObject);
    }

    public static final boolean D(FinderObject finderObject) {
        String username;
        if (finderObject == null || (username = finderObject.getUsername()) == null) {
            username = "";
        }
        q12.b bVarT = k12.a.T(k12.b.f285577e, username, false, 2, null);
        return (bVarT == null || bVarT.F0() || !bVarT.E0()) ? false : true;
    }

    public static final boolean E(vf2 vf2Var, long j16) {
        if (vf2Var == null || ((g81) vf2Var.getCustom(3)) == null) {
            return false;
        }
        ar4 ar4Var = (ar4) vf2Var.getCustom(4);
        return j16 >= ((long) ((ar4Var != null ? ar4Var.getInteger(0) : 0) * 1000));
    }

    public static final int F(FinderObject finderObject) {
        if (C(finderObject)) {
            return 1;
        }
        return a20.f118939a.W0();
    }

    public static final boolean a(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        return (finderObject.getPermissionFlag() & 2) == 0;
    }

    public static final boolean b(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        return (finderObject.getPermissionFlag() & 32) == 0;
    }

    public static final boolean c(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        return (finderObject.getPermissionFlag() & 128) == 0;
    }

    public static final boolean d(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.f420503m4).getValue()).p()).intValue() == 1) {
            return false;
        }
        return !ah0.v.y(finderObject.getLiveInfo() != null ? r3.getInteger(55) : 0, 65536);
    }

    public static final boolean e(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        return (finderObject.getPermissionFlag() & 1) == 0;
    }

    public static final boolean f(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        return (finderObject.getPermissionFlag() & 2048) == 0;
    }

    public static final boolean g(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        return (finderObject.getPermissionFlag() & 2097152) == 0;
    }

    public static final boolean h(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        zd2 object_extend = finderObject.getObject_extend();
        return ((object_extend != null ? object_extend.getLong(30) : 0L) & 64) == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int i(com.tencent.mm.protocal.protobuf.FinderObject r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r5, r0)
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r0 = r5.getObjectDesc()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L1f
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r0 = r5.getObjectDesc()
            if (r0 == 0) goto L1c
            int r0 = r0.getMediaType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L1d
        L1c:
            r0 = r1
        L1d:
            if (r0 != 0) goto L34
        L1f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "obj "
            r0.<init>(r3)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.String r4 = "FinderExt"
            com.tencent.mm.sdk.platformtools.m2.o(r4, r0, r3)
        L34:
            java.util.List r0 = r()
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r3 = r5.getObjectDesc()
            if (r3 == 0) goto L46
            int r1 = r3.getMediaType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L46:
            boolean r0 = ph5.n0.M(r0, r1)
            if (r0 == 0) goto L57
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r5 = r5.getObjectDesc()
            if (r5 == 0) goto L56
            int r2 = r5.getMediaType()
        L56:
            return r2
        L57:
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r0 = r5.getObjectDesc()
            r1 = 1
            if (r0 == 0) goto L6c
            java.util.LinkedList r0 = r0.getMedia()
            if (r0 == 0) goto L6c
            int r0 = r0.size()
            if (r0 != 0) goto L6c
            r0 = r1
            goto L6d
        L6c:
            r0 = r2
        L6d:
            if (r0 == 0) goto L7a
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r5 = r5.getObjectDesc()
            if (r5 == 0) goto L79
            int r2 = r5.getMediaType()
        L79:
            return r2
        L7a:
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r0 = r5.getObjectDesc()
            if (r0 == 0) goto L93
            java.util.LinkedList r0 = r0.getMedia()
            if (r0 == 0) goto L93
            java.lang.Object r0 = r0.get(r2)
            com.tencent.mm.protocal.protobuf.FinderMedia r0 = (com.tencent.mm.protocal.protobuf.FinderMedia) r0
            if (r0 == 0) goto L93
            int r0 = r0.getMediaType()
            goto L94
        L93:
            r0 = r2
        L94:
            java.util.List r3 = r()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            boolean r3 = r3.contains(r4)
            if (r3 != 0) goto La3
            return r0
        La3:
            r3 = 4
            r4 = 8
            if (r0 != r3) goto Lbb
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r3 = r5.getObjectDesc()
            if (r3 == 0) goto Lb8
            java.util.LinkedList r3 = r3.getMedia()
            if (r3 == 0) goto Lb8
            int r2 = r3.size()
        Lb8:
            if (r2 <= r1) goto Lbb
            return r4
        Lbb:
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r5 = r5.getObjectDesc()
            if (r5 == 0) goto Lde
            java.util.LinkedList r5 = r5.getMedia()
            if (r5 == 0) goto Lde
            java.util.Iterator r5 = r5.iterator()
        Lcb:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto Lde
            java.lang.Object r1 = r5.next()
            com.tencent.mm.protocal.protobuf.FinderMedia r1 = (com.tencent.mm.protocal.protobuf.FinderMedia) r1
            int r1 = r1.getMediaType()
            if (r1 == r0) goto Lcb
            return r4
        Lde:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j42.i0.i(com.tencent.mm.protocal.protobuf.FinderObject):int");
    }

    public static final String j(List list) {
        String str;
        StringBuffer stringBuffer;
        Iterator it;
        int i16;
        String str2;
        yw0 yw0Var;
        String str3 = "null";
        if (list == null) {
            return "null";
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("onCgiBack: count:" + list.size());
        StringBuffer stringBuffer3 = new StringBuffer();
        Iterator it5 = list.iterator();
        int i17 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            FinderObject finderObject = (FinderObject) next;
            String strN = n(finderObject);
            String strK = k(finderObject);
            String strP = p(finderObject);
            ay0 foldedLayout = finderObject.getFoldedLayout();
            if (foldedLayout != null) {
                if (foldedLayout.getList(1).size() > 0) {
                    stringBuffer3.append("PARENT_ID:id:".concat(ah0.v.t(finderObject.getId())));
                    stringBuffer3.append("FL>>>");
                }
                LinkedList list2 = foldedLayout.getList(1);
                if (list2 != null) {
                    Iterator it6 = list2.iterator();
                    while (it6.hasNext()) {
                        FinderObject finderObject2 = (FinderObject) it6.next();
                        kotlin.jvm.internal.o.d(finderObject2);
                        String str4 = str3;
                        Iterator it7 = it5;
                        Iterator it8 = it6;
                        stringBuffer3.append("#[id:" + ah0.v.t(finderObject2.getId()) + ",md:" + n(finderObject2) + ",d:" + k(finderObject2) + "] " + p(finderObject2));
                        str3 = str4;
                        it5 = it7;
                        it6 = it8;
                        i18 = i18;
                        stringBuffer2 = stringBuffer2;
                    }
                }
                str = str3;
                stringBuffer = stringBuffer2;
                it = it5;
                i16 = i18;
                if (foldedLayout.getList(1).size() > 0) {
                    stringBuffer3.append("<<FL\n");
                }
            } else {
                str = str3;
                stringBuffer = stringBuffer2;
                it = it5;
                i16 = i18;
            }
            StringBuilder sb6 = new StringBuilder(";[*");
            sb6.append(i17);
            sb6.append(" id:");
            sb6.append(ah0.v.t(finderObject.getId()));
            sb6.append(",md:");
            sb6.append(strN);
            sb6.append(",d:");
            sb6.append(strK);
            sb6.append("] ");
            sb6.append(strP);
            sb6.append(',');
            sb6.append(qd2.a.f335566a.y(finderObject.getLiveInfo()));
            sb6.append(", exitCacheInfo:");
            zd2 object_extend = finderObject.getObject_extend();
            if (object_extend != null && (yw0Var = (yw0) object_extend.getCustom(48)) != null) {
                str2 = "{" + yw0Var.getInteger(1) + ", " + yw0Var.getInteger(2) + ", " + yw0Var.getInteger(0) + '}';
                if (str2 == null) {
                }
                sb6.append(str2);
                stringBuffer2 = stringBuffer;
                stringBuffer2.append(sb6.toString());
                str3 = str;
                it5 = it;
                i17 = i16;
            }
            str2 = str;
            sb6.append(str2);
            stringBuffer2 = stringBuffer;
            stringBuffer2.append(sb6.toString());
            str3 = str;
            it5 = it;
            i17 = i16;
        }
        boolean z16 = true;
        if (stringBuffer3.length() <= 0) {
            z16 = false;
        }
        if (z16) {
            stringBuffer2.append("\n" + ((Object) stringBuffer3));
        }
        String string = stringBuffer2.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static final String k(FinderObject finderObject) {
        String description;
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc == null || (description = objectDesc.getDescription()) == null) {
            return "";
        }
        String strSubstring = description.substring(0, Math.min(description.length(), 7));
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String l(FinderObject finderObject) {
        FinderObjectDesc objectDesc;
        String strConcat;
        if (finderObject != null && (objectDesc = finderObject.getObjectDesc()) != null) {
            String strK = w.k(objectDesc.getDescription(), 0, 0, 3, null);
            int mediaType = objectDesc.getMediaType();
            if (mediaType == 2) {
                strConcat = "IMG-".concat(strK);
            } else if (mediaType == 4) {
                strConcat = "VIDEO-".concat(strK);
            } else if (mediaType != 9) {
                strConcat = objectDesc.getMediaType() + '-' + strK;
            } else {
                strConcat = "LIVE-".concat(strK);
            }
            if (strConcat != null) {
                return strConcat;
            }
        }
        return String.valueOf(finderObject);
    }

    public static final String m(FinderObject finderObject, boolean z16) {
        String strConcat;
        StringBuilder sb6 = new StringBuilder("NIL.");
        sb6.append(l(finderObject));
        sb6.append('.');
        if (z16) {
            strConcat = ".".concat(ah0.v.t(finderObject != null ? finderObject.getId() : 0L));
        } else {
            strConcat = "";
        }
        sb6.append(strConcat);
        return sb6.toString();
    }

    public static final String n(FinderObject finderObject) {
        String strB;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        String url;
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.Y(media, 0)) == null || (url = finderMedia.getUrl()) == null) {
            strB = null;
        } else {
            char[] cArr = z2.f182641a;
            strB = z2.b(url.getBytes());
        }
        return strB == null ? "" : strB;
    }

    public static final String o(List list) {
        if (list == null) {
            return "null";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("count:" + list.size() + " \n");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j5 j5Var = (j5) it.next();
            if (j5Var instanceof BaseFinderFeed) {
                StringBuilder sb6 = new StringBuilder("id:");
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                sb6.append(ah0.v.t(baseFinderFeed.getFeedObject().getId()));
                sb6.append(" nick:");
                sb6.append(baseFinderFeed.getFeedObject().getNickName());
                sb6.append(" flag:");
                sb6.append(baseFinderFeed.getFeedObject().getFeedObject().getFunc_flag());
                sb6.append(" livestate:");
                jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
                sb6.append(liveInfo != null ? Integer.valueOf(liveInfo.getInteger(2)) : null);
                sb6.append(" \n");
                stringBuffer.append(sb6.toString());
            } else {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(j5Var);
                sb7.append('\n');
                stringBuffer.append(sb7.toString());
            }
        }
        String string = stringBuffer.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static final String p(FinderObject finderObject) {
        LinkedList<FinderMedia> media;
        LinkedList<FinderMedia> media2;
        FinderMedia finderMedia;
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        int mediaType = -1;
        int mediaType2 = objectDesc != null ? objectDesc.getMediaType() : -1;
        FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
        int size = 0;
        if (objectDesc2 != null && (media2 = objectDesc2.getMedia()) != null && (finderMedia = (FinderMedia) ph5.n0.Y(media2, 0)) != null) {
            mediaType = finderMedia.getMediaType();
        }
        FinderObjectDesc objectDesc3 = finderObject.getObjectDesc();
        if (objectDesc3 != null && (media = objectDesc3.getMedia()) != null) {
            size = media.size();
        }
        return "t:" + mediaType2 + ',' + mediaType + ";s:" + size;
    }

    public static final boolean q(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        return (finderObject.getPermissionFlag() & 4194304) > 0;
    }

    public static final List r() {
        return (List) ((oh5.n) f276623a).getValue();
    }

    public static final FinderJumpInfo s(FinderObject finderObject) {
        zc2 zc2Var;
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        zd2 object_extend = finderObject.getObject_extend();
        if (object_extend == null || (zc2Var = (zc2) object_extend.getCustom(4)) == null) {
            return null;
        }
        return (FinderJumpInfo) zc2Var.getCustom(6);
    }

    public static final String t(FinderObject finderObject, int i16) {
        String username;
        if (!C(finderObject)) {
            if (i16 == 2) {
                return w1.m();
            }
            s1 s1VarB = b32.h.f11556a.b(k12.b.f285577e.m0());
            return s1VarB != null ? s1VarB.G0() : "";
        }
        if (finderObject == null || (username = finderObject.getUsername()) == null) {
            username = "";
        }
        q12.b bVarT = k12.a.T(k12.b.f285577e, username, false, 2, null);
        String str = bVarT != null ? bVarT.field_nickname : null;
        return str == null ? "" : str;
    }

    public static final String u(FinderObject finderObject, int i16) {
        String username;
        if (C(finderObject)) {
            return (finderObject == null || (username = finderObject.getUsername()) == null) ? "" : username;
        }
        if (i16 != 2) {
            return k12.b.f285577e.m0();
        }
        String strS = w1.s();
        kotlin.jvm.internal.o.d(strS);
        return strS;
    }

    public static final boolean v(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        return ((finderObject.getPermissionFlag() & 8192) > 0) || (finderObject.getLiveInfo() != null ? d(finderObject) ^ true : false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean w(com.tencent.mm.plugin.finder.storage.FinderItem r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r4, r0)
            com.tencent.mm.plugin.finder.storage.a20 r0 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r0 = com.tencent.mm.plugin.finder.storage.a20.f118959b4
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            o32.g r0 = (o32.g) r0
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L5e
            int r0 = r4.getMediaType()
            r2 = 9
            r3 = 0
            if (r0 != r2) goto L59
            java.lang.Class<s00.x0> r0 = s00.x0.class
            bv4.m r0 = bv4.n0.c(r0)
            s00.x0 r0 = (s00.x0) r0
            com.tencent.mm.protocal.protobuf.FinderObject r2 = r4.getFeedObject()
            wq4.jp1 r2 = r2.getLiveInfo()
            com.tencent.mm.feature.finder.live.v4 r0 = (com.tencent.mm.feature.finder.live.v4) r0
            boolean r0 = r0.ae(r2)
            if (r0 != 0) goto L57
            java.lang.Class<zb5.i0> r0 = zb5.i0.class
            bv4.m r0 = bv4.n0.c(r0)
            zb5.i0 r0 = (zb5.i0) r0
            com.tencent.mm.protocal.protobuf.FinderObject r4 = r4.getFeedObject()
            wq4.jp1 r4 = r4.getLiveInfo()
            v52.y4 r0 = (v52.y4) r0
            boolean r4 = r0.ya(r4)
            if (r4 == 0) goto L59
        L57:
            r4 = r1
            goto L5a
        L59:
            r4 = r3
        L5a:
            if (r4 == 0) goto L5d
            goto L5e
        L5d:
            r1 = r3
        L5e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j42.i0.w(com.tencent.mm.plugin.finder.storage.FinderItem):boolean");
    }

    public static final boolean x(FinderObject finderObject) {
        LinkedList<FinderMedia> media;
        LinkedList<FinderMedia> media2;
        FinderMedia finderMedia;
        LinkedList<FinderMedia> media3;
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        if (oj.A() || oj.Q()) {
            FinderObjectDesc objectDesc = finderObject.getObjectDesc();
            if (15 == (objectDesc != null ? objectDesc.getMediaType() : 0)) {
                af2 place_holder_info = finderObject.getPlace_holder_info();
                if (place_holder_info != null && place_holder_info.getInteger(2) == 9) {
                    return false;
                }
            }
        }
        List listR = r();
        FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
        if (listR.contains(Integer.valueOf(objectDesc2 != null ? objectDesc2.getMediaType() : 0))) {
            return true;
        }
        FinderObjectDesc objectDesc3 = finderObject.getObjectDesc();
        if ((objectDesc3 == null || (media3 = objectDesc3.getMedia()) == null || media3.size() != 0) ? false : true) {
            return false;
        }
        FinderObjectDesc objectDesc4 = finderObject.getObjectDesc();
        int mediaType = (objectDesc4 == null || (media2 = objectDesc4.getMedia()) == null || (finderMedia = media2.get(0)) == null) ? 0 : finderMedia.getMediaType();
        if (!r().contains(Integer.valueOf(mediaType))) {
            return false;
        }
        FinderObjectDesc objectDesc5 = finderObject.getObjectDesc();
        if (objectDesc5 != null && (media = objectDesc5.getMedia()) != null) {
            Iterator<T> it = media.iterator();
            while (it.hasNext()) {
                if (((FinderMedia) it.next()).getMediaType() != mediaType) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean y(FinderObject finderObject, boolean z16) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        boolean z17 = (finderObject.getAdFlag() & 8) > 0 || (finderObject.getAdFlag() & 128) > 0;
        if (z16) {
            return z17 || (finderObject.getAdFlag() & 64) > 0;
        }
        return z17;
    }

    public static /* synthetic */ boolean z(FinderObject finderObject, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        return y(finderObject, z16);
    }
}
