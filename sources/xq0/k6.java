package xq0;

import android.os.Bundle;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.vt2;

/* loaded from: classes6.dex */
public final class k6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecordConfigProvider f426477e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f426478f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ jr0.u f426479g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJTime f426480h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f426481i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ vt2 f426482m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f426483n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(ShootComposingPluginLayout shootComposingPluginLayout, RecordConfigProvider recordConfigProvider, String str, jr0.u uVar, MJTime mJTime, int i16, vt2 vt2Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426476d = shootComposingPluginLayout;
        this.f426477e = recordConfigProvider;
        this.f426478f = str;
        this.f426479g = uVar;
        this.f426480h = mJTime;
        this.f426481i = i16;
        this.f426482m = vt2Var;
        this.f426483n = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k6(this.f426476d, this.f426477e, this.f426478f, this.f426479g, this.f426480h, this.f426481i, this.f426482m, this.f426483n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Integer num;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (this.f426476d.getLoadingDialog().isShowing()) {
            this.f426476d.getLoadingDialog().dismiss();
        }
        this.f426476d.f65467s1 = true;
        Bundle bundle = this.f426477e.M;
        if (bundle != null) {
            bundle.remove("KEY_ORIGIN_MUSIC_PATH");
        }
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426476d;
        RecordConfigProvider recordConfigProvider = this.f426477e;
        zn0.b bVarN0 = shootComposingPluginLayout.N0(recordConfigProvider, this.f426478f, this.f426479g);
        Bundle bundle2 = recordConfigProvider.M;
        if (bundle2 != null) {
            bundle2.putString("ShootComposingUI.KEY_ORIGIN_MUSIC_ID", bVarN0 != null ? bVarN0.f446348a : null);
        }
        Bundle bundle3 = recordConfigProvider.M;
        if (bundle3 != null) {
            bundle3.putByteArray("ShootComposingUI.KEY_ORIGIN_MUSIC_INFO", bVarN0 != null ? bVarN0.f446349b : null);
        }
        Bundle bundle4 = recordConfigProvider.M;
        if (bundle4 != null) {
            bundle4.putInt("ShootComposingUI.KEY_MEDIA_EXTRA_MUSIC_SOURCE", (bVarN0 == null || (num = bVarN0.f446350c) == null) ? 0 : num.intValue());
        }
        Bundle bundle5 = recordConfigProvider.M;
        if (bundle5 != null) {
            bundle5.putByteArray("ShootComposingUI.MEDIA_EXTRA_MUSIC", bVarN0 != null ? bVarN0.f446351d : null);
        }
        Bundle bundle6 = this.f426477e.M;
        if (bundle6 != null) {
            MJTime mJTime = this.f426480h;
            bundle6.putDouble("ShootComposingUI.SHOOT_TEMPLATE_COVER_START_TIME", mJTime != null ? mJTime.toSeconds() : 0.0d);
        }
        return Boolean.valueOf(gi3.i.f247264a.g(this.f426476d.getContext(), 292, 0, 0, this.f426477e, this.f426481i, 0, true, this.f426482m, false, this.f426483n));
    }
}
