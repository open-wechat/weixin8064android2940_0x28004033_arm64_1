package com.tencent.mm.plugin.recordvideo.plugin.parent;

import ah0.v;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.StoryDoPublishStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryQuitPublishStruct;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.StoryFakeVideoPlayView;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tav.core.AssetExtension;
import ei3.s;
import fn0.b;
import gi3.e;
import hj3.c2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import ki3.r4;
import ki3.y0;
import kj3.a;
import kj3.b0;
import kj3.c0;
import kj3.l;
import kj3.n;
import kj3.z;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import rd5.t0;
import rd5.u0;
import ui3.y;
import wk5.i0;
import wq4.k24;
import yi3.h;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\b\u0010\u0004\u001a\u00020\u0003H\u0016\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/Image2VideoPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BaseEditVideoPluginLayout;", "Lui3/z;", "Landroid/view/View;", "getPlayerView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class Image2VideoPluginLayout extends BaseEditVideoPluginLayout {
    public y0 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Image2VideoPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout
    public View getPlayerView() {
        Context context = getContext();
        o.f(context, "getContext(...)");
        StoryFakeVideoPlayView storyFakeVideoPlayView = new StoryFakeVideoPlayView(context);
        storyFakeVideoPlayView.setAlpha(0.0f);
        m2.j("MicroMsg.Image2VideoPluginLayout", "playerView :" + storyFakeVideoPlayView, null);
        y0 y0Var = new y0(storyFakeVideoPlayView, this);
        this.D = y0Var;
        getPluginList().add(y0Var);
        return storyFakeVideoPlayView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, ui3.z
    public void l(y status, Bundle bundle) throws JSONException {
        int i16;
        ArrayList arrayList;
        ArrayList<String> arrayList2;
        b bVar;
        o.g(status, "status");
        if (status != y.f373223l1) {
            m2.j("MicroMsg.Image2VideoPluginLayout", "statusChange " + status + " ,param : " + bundle, null);
        }
        int iOrdinal = status.ordinal();
        if (iOrdinal != 61) {
            if (iOrdinal == 65) {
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
                boolean zC = getAddMusicPlugin().c();
                AudioCacheInfo audioCacheInfo = getAddMusicPlugin().f364774n;
                ArrayList arrayListD = getItemContainerPlugin().d(null);
                ArrayList arrayListC = getItemContainerPlugin().c();
                float[] fArrB = getItemContainerPlugin().b();
                int i18 = 0;
                int i19 = 0;
                y0 y0Var = this.D;
                if (y0Var == null || (bVar = y0Var.f290320e) == null || (arrayList = bVar.f231933k) == null) {
                    arrayList = new ArrayList();
                }
                s sVar = new s(zC, audioCacheInfo, arrayListD, arrayListC, fArrB, i18, i19, arrayList, null, getItemContainerPlugin().g(), 256, null);
                m2.j("MicroMsg.Image2VideoPluginLayout", "edit config: " + sVar, null);
                getReMuxPlugin().l(sVar);
                h hVar = h.f437076a;
                hVar.n("KEY_ADD_EMOJI_COUNT_INT", Integer.valueOf(getItemContainerPlugin().e()));
                hVar.n("KEY_ADD_TEXT_COUNT_INT", Integer.valueOf(getItemContainerPlugin().f()));
                hVar.n("KEY_SELECT_MUSIC_INT", Integer.valueOf(getAddMusicPlugin().f364774n == null ? 0 : 1));
                hVar.n("KEY_SELECT_ORIGIN_INT", Integer.valueOf(!getAddMusicPlugin().c() ? 1 : 0));
                hVar.n("KEY_AFTER_EDIT_INT", 1);
                hVar.h();
                Iterator it = getItemContainerPlugin().c().iterator();
                int i26 = 0;
                int i27 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    a aVar = (a) it.next();
                    int iOrdinal2 = aVar.f290585a.ordinal();
                    if (iOrdinal2 == 0) {
                        i27++;
                    } else if (iOrdinal2 == 1) {
                        i26++;
                    } else if (iOrdinal2 == 2) {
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
                    } else if (iOrdinal2 == 3) {
                        h.f437079d.B = 1L;
                    } else if (iOrdinal2 == 4) {
                        h.f437079d.A = 1L;
                    }
                }
                StoryDoPublishStruct storyDoPublishStruct4 = h.f437079d;
                storyDoPublishStruct4.f57956l = i26;
                storyDoPublishStruct4.f57957m = i27;
                storyDoPublishStruct4.f57968x = getMoreMenuPlugin().f290029m ? 1L : 0L;
                StoryDoPublishStruct storyDoPublishStruct5 = h.f437079d;
                AudioCacheInfo audioCacheInfo2 = getAddMusicPlugin().f364774n;
                storyDoPublishStruct5.f57967w = (audioCacheInfo2 != null && audioCacheInfo2.f146504p == 4) == true ? 1L : 0L;
                StringBuilder sb7 = new StringBuilder();
                b captureInfo = getCaptureInfo();
                if (captureInfo != null && (arrayList2 = captureInfo.f231933k) != null) {
                    for (String str : arrayList2) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(options);
                        arrayList3.add(str);
                        Object obj = new Object();
                        Collections.reverse(arrayList3);
                        ie0.a.d(obj, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/parent/Image2VideoPluginLayout", "prepareImageSizeReport", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                        ie0.a.e(obj, BitmapFactory.decodeFile((String) arrayList3.get(0), (BitmapFactory.Options) arrayList3.get(1)), "com/tencent/mm/plugin/recordvideo/plugin/parent/Image2VideoPluginLayout", "prepareImageSizeReport", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                        int i28 = options.outWidth;
                        sb7.append(options.outHeight + ':' + i28 + "||");
                    }
                }
                int iLastIndexOf = sb7.lastIndexOf("||");
                if (iLastIndexOf >= 0) {
                    StoryDoPublishStruct storyDoPublishStruct6 = h.f437079d;
                    storyDoPublishStruct6.C = storyDoPublishStruct6.b("PhotoWidthHeightScales", sb7.substring(0, iLastIndexOf).toString(), true);
                }
                h hVar2 = h.f437076a;
                hVar2.d(13);
                h.f437079d.f57953i = System.currentTimeMillis();
                RecordConfigProvider configProvider = getConfigProvider();
                hVar2.g(configProvider != null ? configProvider.F : 0);
                return;
            }
            super.l(status, bundle);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public boolean onBackPress() {
        if (super.onBackPress()) {
            return true;
        }
        m2.j("MicroMsg.Image2VideoPluginLayout", "onBackPress", null);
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
        uh3.y navigator = getNavigator();
        if (navigator == null) {
            return true;
        }
        uh3.y.a(navigator, 0, null, 2, null);
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(b bVar) {
        int size;
        super.q(bVar);
        m2.j("MicroMsg.Image2VideoPluginLayout", "loadCurrentPage info " + bVar, null);
        if (bVar != null) {
            y0 y0Var = this.D;
            if (y0Var != null) {
                m2.j("MicroMsg.EditPhotoToVideoPlugin", "start preview " + bVar, null);
                y0Var.f290320e = bVar;
                boolean z16 = false;
                y0Var.f290319d.setVisibility(0);
                y0Var.f290319d.setAlpha(0.0f);
                y0Var.f290319d.setCallback(y0Var.f290321f);
                StoryFakeVideoPlayView storyFakeVideoPlayView = y0Var.f290319d;
                ArrayList imageList = bVar.f231933k;
                storyFakeVideoPlayView.getClass();
                o.g(imageList, "imageList");
                m2.j("MicroMsg.Story.StoryFakeVideoPlayView", AssetExtension.SCENE_PLAY, null);
                c2 c2Var = storyFakeVideoPlayView.f146848m;
                if (c2Var == null) {
                    storyFakeVideoPlayView.f146849n = imageList;
                    storyFakeVideoPlayView.f146848m = new c2(storyFakeVideoPlayView, imageList);
                    u0 u0Var = t0.f344539d;
                    c2 c2Var2 = storyFakeVideoPlayView.f146848m;
                    o.d(c2Var2);
                    ((t0) u0Var).p(c2Var2);
                } else {
                    List list = storyFakeVideoPlayView.f146849n;
                    if (list == null || list.size() != imageList.size() || (size = imageList.size() - 1) < 0) {
                        z16 = true;
                        if (z16 || c2Var.f262154e) {
                            c2Var.f262154e = true;
                            storyFakeVideoPlayView.f146849n = imageList;
                            storyFakeVideoPlayView.f146848m = new c2(storyFakeVideoPlayView, imageList);
                            u0 u0Var2 = t0.f344539d;
                            c2 c2Var22 = storyFakeVideoPlayView.f146848m;
                            o.d(c2Var22);
                            ((t0) u0Var2).p(c2Var22);
                        } else {
                            m2.j("MicroMsg.Story.StoryFakeVideoPlayView", "play same imagelist, do nothing", null);
                        }
                    } else {
                        for (int i16 = 0; x8.D0((String) imageList.get(i16), (String) list.get(i16)); i16++) {
                            if (i16 == size) {
                                z16 = true;
                                break;
                            }
                        }
                        if (z16) {
                        }
                        c2Var.f262154e = true;
                        storyFakeVideoPlayView.f146849n = imageList;
                        storyFakeVideoPlayView.f146848m = new c2(storyFakeVideoPlayView, imageList);
                        u0 u0Var22 = t0.f344539d;
                        c2 c2Var222 = storyFakeVideoPlayView.f146848m;
                        o.d(c2Var222);
                        ((t0) u0Var22).p(c2Var222);
                    }
                }
            }
            r4 reMuxPlugin = getReMuxPlugin();
            RecordConfigProvider configProvider = getConfigProvider();
            o.d(configProvider);
            reMuxPlugin.j(bVar, configProvider);
        }
    }
}
