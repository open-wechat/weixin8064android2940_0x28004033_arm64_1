package xs0;

import android.app.Activity;
import android.os.Vibrator;
import com.tencent.mm.mj_template.album_template.widget.MusicV2State;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o1 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f427424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f427425e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f427426f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c f427427g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(b2 b2Var, String str, com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c cVar, Continuation continuation) {
        super(3, continuation);
        this.f427425e = b2Var;
        this.f427426f = str;
        this.f427427g = cVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c cVar = this.f427427g;
        o1 o1Var = new o1(this.f427425e, this.f427426f, cVar, (Continuation) obj3);
        o1Var.f427424d = (Throwable) obj2;
        oh5.f0 f0Var = oh5.f0.f319900a;
        o1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Activity context;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = (Throwable) this.f427424d;
        b2 b2Var = this.f427425e;
        String str = this.f427426f;
        b2Var.f4(th6, str);
        com.tencent.mm.plugin.recordvideo.ui.editor.music.component.c cVar = this.f427427g;
        if (th6 == null) {
            if (!((MusicV2State) b2Var.f427310v.getValue()).f65658h && (context = b2Var.getContext()) != null) {
                Object systemService = context.getSystemService("vibrator");
                Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
                if (vibrator != null) {
                    vibrator.vibrate(10L);
                }
            }
            if (cVar != null) {
                ((com.tencent.mm.plugin.recordvideo.ui.editor.music.component.e1) cVar).a(new jk3.h(null, 1, null), str);
            }
            b2.D3(b2Var);
        } else if (cVar != null) {
            ((com.tencent.mm.plugin.recordvideo.ui.editor.music.component.e1) cVar).a(new jk3.e(th6), str);
        }
        return oh5.f0.f319900a;
    }
}
