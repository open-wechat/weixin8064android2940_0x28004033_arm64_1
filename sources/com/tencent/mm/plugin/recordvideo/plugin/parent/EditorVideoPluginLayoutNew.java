package com.tencent.mm.plugin.recordvideo.plugin.parent;

import ah0.v;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.StoryDoPublishStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryQuitPublishStruct;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.cropvideo.EditorVideoPlayView;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ei3.s;
import fn0.b;
import gi3.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.regex.Pattern;
import jp1.u;
import ki3.e1;
import ki3.j1;
import ki3.o1;
import ki3.r4;
import kj3.a;
import kj3.b0;
import kj3.c0;
import kj3.l;
import kj3.n;
import kj3.z;
import kk3.d0;
import kk3.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lp1.g;
import org.json.JSONException;
import rd5.t0;
import ui3.w;
import ui3.x;
import ui3.y;
import vs4.c;
import wk5.i0;
import wq4.k24;
import yi3.d;
import yi3.h;
import yi3.j;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/EditorVideoPluginLayoutNew;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BaseEditVideoPluginLayout;", "Lui3/z;", "Landroid/view/View;", "getPlayerView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class EditorVideoPluginLayoutNew extends BaseEditVideoPluginLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorVideoPluginLayoutNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout
    public View getPlayerView() {
        EditorVideoPlayView editorVideoPlayView = new EditorVideoPlayView(getContext());
        m2.j("MicroMsg.EditorVideoPluginLayoutNew", "playerView :" + editorVideoPlayView, null);
        setPreviewPlugin(new o1(editorVideoPlayView, this, (TextView) findViewById(R.id.oyh)));
        getPluginList().add(getPreviewPlugin());
        return editorVideoPlayView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, ui3.z
    public void l(y status, Bundle bundle) throws JSONException {
        int i16;
        ArrayList<String> arrayList;
        o.g(status, "status");
        y yVar = y.f373223l1;
        if (status != yVar) {
            m2.j("MicroMsg.EditorVideoPluginLayoutNew", "statusChange " + status + " ,param : " + bundle, null);
        }
        if (w.f373199a[status.ordinal()] != 1) {
            if (status != yVar) {
                m2.e("MicroMsg.EditorVideoPluginLayoutNew", "unknown status " + status, null);
            }
            super.l(status, bundle);
            return;
        }
        String strB = getBgPlugin().b();
        getPreviewPlugin().release();
        getItemContainerPlugin().onPause();
        getAddMusicPlugin().onPause();
        if (getMoreMenuPlugin().f290029m) {
            Pattern pattern = v.f3296a;
            i16 = 1;
        } else {
            i16 = 0;
        }
        e eVar = e.f247261c;
        eVar.f247263b.putInt("key_extra_feature_flag", i16);
        int i17 = getMoreMenuPlugin().f290030n;
        Bundle bundle2 = eVar.f247263b;
        if (i17 == 2) {
            bundle2.putString("key_group_list", getMoreMenuPlugin().a());
        } else if (getMoreMenuPlugin().f290030n == 3) {
            bundle2.putString("key_black_list", getMoreMenuPlugin().a());
        }
        s sVar = new s(getAddMusicPlugin().c(), getAddMusicPlugin().f364774n, getItemContainerPlugin().d(null), getItemContainerPlugin().c(), getItemContainerPlugin().b(), getPreviewPlugin().f290164o, getPreviewPlugin().f290165p, new ArrayList(), strB, getItemContainerPlugin().g());
        m2.j("MicroMsg.EditorVideoPluginLayoutNew", "edit config: " + sVar, null);
        j jVar = j.f437087a;
        int[] iArr = new int[3];
        iArr[0] = getItemContainerPlugin().e();
        iArr[1] = getItemContainerPlugin().f();
        iArr[2] = getAddMusicPlugin().f364774n == null ? 0 : 1;
        jVar.h(iArr);
        getReMuxPlugin().l(sVar);
        h hVar = h.f437076a;
        hVar.n("KEY_ADD_EMOJI_COUNT_INT", Integer.valueOf(getItemContainerPlugin().e()));
        hVar.n("KEY_ADD_TEXT_COUNT_INT", Integer.valueOf(getItemContainerPlugin().f()));
        hVar.n("KEY_SELECT_MUSIC_INT", Integer.valueOf(getAddMusicPlugin().f364774n == null ? 0 : 1));
        hVar.n("KEY_SELECT_ORIGIN_INT", Integer.valueOf(!getAddMusicPlugin().c() ? 1 : 0));
        hVar.n("KEY_AFTER_EDIT_INT", 1);
        Iterator it = getItemContainerPlugin().c().iterator();
        int i18 = 0;
        int i19 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            a aVar = (a) it.next();
            int iOrdinal = aVar.f290585a.ordinal();
            if (iOrdinal == 0) {
                i19++;
            } else if (iOrdinal == 1) {
                i18++;
            } else if (iOrdinal == 2) {
                f protoBuf = aVar.toProtoBuf();
                o.e(protoBuf, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.LocationItemData");
                k24 k24Var = (k24) protoBuf;
                StoryDoPublishStruct storyDoPublishStruct = h.f437079d;
                String cityName = k24Var.f402829d;
                o.f(cityName, "cityName");
                String poiName = k24Var.f402830e;
                o.f(poiName, "poiName");
                StringBuilder sb6 = new StringBuilder();
                if (!TextUtils.isEmpty(cityName)) {
                    sb6.append(i0.r(cityName, ",", " ", true));
                }
                if (!TextUtils.isEmpty(poiName)) {
                    if ((sb6.length() > 0) != false) {
                        sb6.append("|");
                    }
                    sb6.append(i0.r(poiName, ",", " ", true));
                }
                String string = sb6.toString();
                o.f(string, "toString(...)");
                storyDoPublishStruct.f57960p = storyDoPublishStruct.b("PositionInfo", string, true);
                StoryDoPublishStruct storyDoPublishStruct2 = h.f437079d;
                storyDoPublishStruct2.f57962r = storyDoPublishStruct2.b("PositionLatitude", String.valueOf(k24Var.f402833h), true);
                StoryDoPublishStruct storyDoPublishStruct3 = h.f437079d;
                storyDoPublishStruct3.f57963s = storyDoPublishStruct3.b("PositionLongitude", String.valueOf(k24Var.f402832g), true);
            } else if (iOrdinal == 3) {
                h.f437079d.B = 1L;
            } else if (iOrdinal == 4) {
                h.f437079d.A = 1L;
            }
        }
        StoryDoPublishStruct storyDoPublishStruct4 = h.f437079d;
        storyDoPublishStruct4.f57956l = i18;
        storyDoPublishStruct4.f57957m = i19;
        storyDoPublishStruct4.f57968x = getMoreMenuPlugin().f290029m ? 1L : 0L;
        StringBuilder sb7 = new StringBuilder();
        b captureInfo = getCaptureInfo();
        if (captureInfo != null && (arrayList = captureInfo.f231933k) != null) {
            for (String str : arrayList) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(options);
                arrayList2.add(str);
                Object obj = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/parent/EditorVideoPluginLayoutNew", "prepareImageSizeReport", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                ie0.a.e(obj, BitmapFactory.decodeFile((String) arrayList2.get(0), (BitmapFactory.Options) arrayList2.get(1)), "com/tencent/mm/plugin/recordvideo/plugin/parent/EditorVideoPluginLayoutNew", "prepareImageSizeReport", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                int i26 = options.outWidth;
                sb7.append(options.outHeight + ':' + i26 + "||");
            }
        }
        int iLastIndexOf = sb7.lastIndexOf("||");
        if (iLastIndexOf >= 0) {
            StoryDoPublishStruct storyDoPublishStruct5 = h.f437079d;
            storyDoPublishStruct5.C = storyDoPublishStruct5.b("PhotoWidthHeightScales", sb7.substring(0, iLastIndexOf).toString(), true);
        }
        h hVar2 = h.f437076a;
        hVar2.d(13);
        h.f437079d.f57953i = System.currentTimeMillis();
        RecordConfigProvider configProvider = getConfigProvider();
        hVar2.g(configProvider != null ? configProvider.F : 0);
        hVar2.h();
        ii3.v vVar = ii3.v.f270415i;
        if (vVar != null) {
            vVar.e();
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public boolean onBackPress() {
        if (!super.onBackPress()) {
            m2.j("MicroMsg.EditorVideoPluginLayoutNew", "onBackPress", null);
            h hVar = h.f437076a;
            hVar.n("KEY_AFTER_EDIT_INT", 0);
            hVar.h();
            Iterator<T> it = getItemContainerPlugin().f290329d.getAllItemViews().iterator();
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                n nVar = (n) it.next();
                if (nVar instanceof l) {
                    i16++;
                } else if (nVar instanceof b0) {
                    i17++;
                } else if (nVar instanceof z) {
                    h.f437082g.f58033n = 1L;
                } else if (!(nVar instanceof kj3.v) && (nVar instanceof c0)) {
                    h.f437082g.f58040u = 1L;
                }
            }
            h.f437082g.f58037r = getMoreMenuPlugin().f290029m ? 1L : 0L;
            StoryQuitPublishStruct storyQuitPublishStruct = h.f437082g;
            storyQuitPublishStruct.f58030k = i16;
            storyQuitPublishStruct.f58031l = i17;
            b captureInfo = getCaptureInfo();
            if (captureInfo != null && captureInfo.f231925c) {
                ((t0) t0.f344539d).g(new x(this));
            }
            getPreviewPlugin().reset();
            uh3.y navigator = getNavigator();
            if (navigator != null) {
                uh3.y.a(navigator, 0, null, 2, null);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onDetach() {
        super.onDetach();
        h.f437076a.a("MEDIA_EDIT_PAGE_STAYTIME_LONG", getBrowserTimeMs());
        g.f299044a.j("SnsPublishProcess", "mediaEditPageStaytime_", Long.valueOf(getBrowserTimeMs()), u.f281697e);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(b bVar) {
        d0 d0VarA;
        k1 k1Var;
        m2.j("MicroMsg.EditorVideoPluginLayoutNew", "loadCurrentPage info " + bVar, null);
        super.q(bVar);
        if (bVar != null) {
            kk3.f.f290927c = 0;
            boolean z16 = true;
            if (bVar.a()) {
                kk3.f.f290927c++;
            }
            if (bVar.b()) {
                kk3.f.f290927c++;
            }
            boolean z17 = x8.f182599a;
            SystemClock.elapsedRealtime();
            e1 bgPlugin = getBgPlugin();
            b captureInfo = getCaptureInfo();
            o.d(captureInfo);
            bgPlugin.a(captureInfo, getConfigProvider());
            o1 previewPlugin = getPreviewPlugin();
            b captureInfo2 = getCaptureInfo();
            o.d(captureInfo2);
            RecordConfigProvider configProvider = getConfigProvider();
            previewPlugin.getClass();
            m2.j("MicroMsg.EditVideoPlayPlugin", "start preview " + captureInfo2, null);
            previewPlugin.f290161i = captureInfo2;
            previewPlugin.f290162m = configProvider != null ? configProvider.f146471w : 10000;
            VideoPlayerTextureView videoPlayerTextureView = previewPlugin.f290156d;
            eo.e eVar = new eo.e(videoPlayerTextureView != null ? videoPlayerTextureView.getContext() : null);
            previewPlugin.f290158f = eVar;
            eVar.b();
            if (videoPlayerTextureView != null) {
                videoPlayerTextureView.setVisibility(0);
            }
            if (videoPlayerTextureView != null) {
                videoPlayerTextureView.setAlpha(0.0f);
            }
            if (videoPlayerTextureView != null) {
                videoPlayerTextureView.setVideoPath(captureInfo2.d());
            }
            if ((configProvider != null ? o.b(configProvider.f146466r, Boolean.TRUE) : false) && (d0VarA = e0.f290924a.a(captureInfo2.d())) != null) {
                int i16 = d0VarA.f290913b;
                int i17 = d0VarA.f290912a;
                int i18 = d0VarA.f290915d;
                boolean z18 = i18 == 0 || i18 == 180 ? i17 > i16 : i16 > i17;
                k1 k1Var2 = k1.DEFAULT;
                if (configProvider == null || (k1Var = configProvider.f146464p) == k1Var2) {
                    if (!z18) {
                        if (videoPlayerTextureView != null) {
                            videoPlayerTextureView.setForceScaleFullScreen(true);
                        }
                        if (videoPlayerTextureView != null) {
                            videoPlayerTextureView.setScaleType(k1.COVER);
                        }
                    } else if (videoPlayerTextureView != null) {
                        videoPlayerTextureView.setScaleType(k1Var2);
                    }
                } else if (videoPlayerTextureView != null) {
                    videoPlayerTextureView.setScaleType(k1Var);
                }
                previewPlugin.f290166q = true;
            }
            if (videoPlayerTextureView != null) {
                videoPlayerTextureView.setVideoCallback(previewPlugin.f290168s);
            }
            previewPlugin.f290164o = captureInfo2.f231926d;
            previewPlugin.f290165p = captureInfo2.f231927e;
            TextView textView = previewPlugin.f290157e;
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (textView != null && c.a()) {
                v63.u.f379432a.postToWorker(new j1(previewPlugin, textView));
            }
            SystemClock.elapsedRealtime();
            r4 reMuxPlugin = getReMuxPlugin();
            RecordConfigProvider configProvider2 = getConfigProvider();
            o.d(configProvider2);
            reMuxPlugin.j(bVar, configProvider2);
            SystemClock.elapsedRealtime();
            mi3.l cropVideoPlugin = getCropVideoPlugin();
            b captureInfo3 = getCaptureInfo();
            o.d(captureInfo3);
            RecordConfigProvider configProvider3 = getConfigProvider();
            o.d(configProvider3);
            cropVideoPlugin.getClass();
            cropVideoPlugin.f305538o = captureInfo3;
            cropVideoPlugin.f305539p = configProvider3;
            SystemClock.elapsedRealtime();
            Bundle bundle = bVar.f231936n;
            if (bundle != null) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("AUDIO_CACHE_INFO_LIST_KEY");
                Bundle bundle2 = bVar.f231936n;
                o.d(bundle2);
                int i19 = bundle2.getInt("AUDIO_CACHE_INFO_INDEX_KEY", 0);
                if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                    ti3.e addMusicPlugin = getAddMusicPlugin();
                    addMusicPlugin.getClass();
                    addMusicPlugin.b().addAudioListForAudioCache(i19, parcelableArrayList);
                }
            }
            h hVar = h.f437076a;
            hVar.n("KEY_MEDIA_TYPE_INT", 2);
            hVar.n("KEY_ORIGIN_MEDIA_DURATION_MS_LONG", Integer.valueOf(bVar.f231927e));
            hVar.n("KEY_ENTER_EDIT_PAGE_TIME_MS_LONG", Long.valueOf(System.currentTimeMillis()));
            hVar.n("KEY_EDIT_PUBLISHID_INT", Long.valueOf(System.currentTimeMillis()));
            hVar.n("KEY_EDIT_SESSION_ID", Long.valueOf(System.currentTimeMillis()));
            Object objB = hVar.l().b("KEY_EDIT_SESSION_ID", 0L);
            o.f(objB, "getReportValue(...)");
            d.f437065d = ((Number) objB).longValue();
            h.f437079d.f57952h = System.currentTimeMillis();
            StoryDoPublishStruct storyDoPublishStruct = h.f437079d;
            ArrayList arrayList = bVar.f231933k;
            storyDoPublishStruct.f57969y = !(arrayList == null || arrayList.isEmpty()) ? 1L : 2L;
            h.f437079d.f57970z = bVar.f231933k.size();
            StoryQuitPublishStruct storyQuitPublishStruct = h.f437082g;
            ArrayList arrayList2 = bVar.f231933k;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                z16 = false;
            }
            storyQuitPublishStruct.f58038s = z16 ? 2L : 1L;
            h.f437082g.f58039t = bVar.f231933k.size();
            if (bVar.f231925c) {
                j jVar = j.f437087a;
                jVar.r(bVar.f231923a);
                jVar.s(bVar.f231928f);
            } else {
                j.f437087a.p(bVar.f231923a);
            }
            j.f437087a.g(getConfigProvider());
            b captureInfo4 = getCaptureInfo();
            o.d(captureInfo4);
            if (captureInfo4.f231925c) {
                return;
            }
            RecordConfigProvider configProvider4 = getConfigProvider();
            if ((configProvider4 != null ? configProvider4.F : 0) > 0) {
                hVar.n("KEY_MEDIA_SOURCE_INT", 0);
            }
        }
    }
}
