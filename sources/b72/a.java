package b72;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import com.tencent.mm.rfx.RfxPagDecoder;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.ts1;

/* loaded from: classes9.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ts1 f12855d;

    /* renamed from: e */
    public final /* synthetic */ RfxPagFile f12856e;

    /* renamed from: f */
    public final /* synthetic */ MMPAGView f12857f;

    /* renamed from: g */
    public final /* synthetic */ RfxPagFile f12858g;

    /* renamed from: h */
    public final /* synthetic */ String f12859h;

    /* renamed from: i */
    public final /* synthetic */ AnchorMilestoneShareView f12860i;

    /* renamed from: m */
    public final /* synthetic */ View f12861m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ts1 ts1Var, RfxPagFile rfxPagFile, MMPAGView mMPAGView, RfxPagFile rfxPagFile2, String str, AnchorMilestoneShareView anchorMilestoneShareView, View view, Continuation continuation) {
        super(2, continuation);
        this.f12855d = ts1Var;
        this.f12856e = rfxPagFile;
        this.f12857f = mMPAGView;
        this.f12858g = rfxPagFile2;
        this.f12859h = str;
        this.f12860i = anchorMilestoneShareView;
        this.f12861m = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f12855d, this.f12856e, this.f12857f, this.f12858g, this.f12859h, this.f12860i, this.f12861m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String string = this.f12855d.getString(2);
        RfxPagFile pagCompositionForView = this.f12856e;
        kotlin.jvm.internal.o.f(pagCompositionForView, "$pagCompositionForView");
        b.a(pagCompositionForView, "customText", string);
        MMPAGView mMPAGView = this.f12857f;
        mMPAGView.o(true);
        mMPAGView.setComposition(pagCompositionForView);
        mMPAGView.setRepeatCount(1);
        RfxPagFile pagCompositionForBitmap = this.f12858g;
        kotlin.jvm.internal.o.f(pagCompositionForBitmap, "$pagCompositionForBitmap");
        b.a(pagCompositionForBitmap, "customText", string);
        RfxPagDecoder rfxPagDecoderMake = RfxPagDecoder.Make(pagCompositionForBitmap);
        int iNumFrames = rfxPagDecoderMake.numFrames() - 1;
        Bitmap bitmapFrameAtIndex = rfxPagDecoderMake.frameAtIndex(iNumFrames);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Boolean.FALSE);
        arrayList.add(config);
        Collections.reverse(arrayList);
        ie0.a.d(bitmapFrameAtIndex, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/view/AnchorMilestoneShareView$asyncConfigPag$1$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
        Bitmap bitmapCopy = bitmapFrameAtIndex.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
        ie0.a.e(bitmapFrameAtIndex, bitmapCopy, "com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/view/AnchorMilestoneShareView$asyncConfigPag$1$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
        boolean z16 = bitmapCopy != null;
        String str = this.f12859h;
        if (z16) {
            m2.j("FinderLiveAnchorMilestoneShareView", "get bitmap from pagView: " + mMPAGView + ", pagUrl:" + str + ", index:" + iNumFrames, null);
            int i16 = AnchorMilestoneShareView.f105707t;
            AnchorMilestoneShareView anchorMilestoneShareView = this.f12860i;
            View view = this.f12861m;
            anchorMilestoneShareView.e(view);
            z zVar = (z) ((LinkedHashMap) anchorMilestoneShareView.f105719r).get(view);
            if (zVar != null) {
                zVar.f12931b = bitmapCopy;
            }
        } else {
            m2.e("FinderLiveAnchorMilestoneShareView", "cannot get bitmap from pagView: " + mMPAGView + ", pagUrl:" + str, null);
        }
        return f0.f319900a;
    }
}
