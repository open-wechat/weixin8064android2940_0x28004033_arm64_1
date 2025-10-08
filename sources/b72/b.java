package b72;

import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import com.tencent.mm.rfx.RfxPagComposition;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.rfx.RfxPagLayer;
import com.tencent.mm.rfx.RfxPagTextLayer;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.ts1;

/* loaded from: classes9.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f12863d;

    /* renamed from: e, reason: collision with root package name */
    public int f12864e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ts1 f12865f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12866g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f12867h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f12868i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ts1 ts1Var, AnchorMilestoneShareView anchorMilestoneShareView, MMPAGView mMPAGView, View view, Continuation continuation) {
        super(2, continuation);
        this.f12865f = ts1Var;
        this.f12866g = anchorMilestoneShareView;
        this.f12867h = mMPAGView;
        this.f12868i = view;
    }

    public static final void a(RfxPagComposition rfxPagComposition, String str, String str2) {
        RfxPagLayer[] layersByName;
        if (!(str2 != null) || (layersByName = rfxPagComposition.getLayersByName(str)) == null) {
            return;
        }
        for (RfxPagLayer rfxPagLayer : layersByName) {
            if (rfxPagLayer.layerType() == 3 && (rfxPagLayer instanceof RfxPagTextLayer)) {
                ((RfxPagTextLayer) rfxPagLayer).setText(str2);
            }
        }
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f12865f, this.f12866g, this.f12867h, this.f12868i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f12864e;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ts1 ts1Var = this.f12865f;
            String string2 = ts1Var.getString(6);
            if (string2 == null || (string = ts1Var.getString(7)) == null) {
                return f0Var;
            }
            this.f12863d = string2;
            this.f12864e = 1;
            Object objB = AnchorMilestoneShareView.b(this.f12866g, string2, string, this);
            if (objB == aVar) {
                return aVar;
            }
            str = string2;
            obj = objB;
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = (String) this.f12863d;
            ResultKt.throwOnFailure(obj);
            str = str2;
        }
        String str3 = (String) obj;
        if (str3 == null) {
            return f0Var;
        }
        RfxPagFile rfxPagFileLoad = RfxPagFile.Load(str3);
        RfxPagFile rfxPagFileLoad2 = RfxPagFile.Load(str3);
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        a aVar2 = new a(this.f12865f, rfxPagFileLoad, this.f12867h, rfxPagFileLoad2, str, this.f12866g, this.f12868i, null);
        this.f12863d = null;
        this.f12864e = 2;
        return kotlinx.coroutines.l.g(f3Var, aVar2, this) == aVar ? aVar : f0Var;
    }
}
