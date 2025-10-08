package od2;

import android.widget.TextView;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class q7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f318494d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y7 f318495e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sq1 f318496f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x4 f318497g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(h7 h7Var, y7 y7Var, sq1 sq1Var, x4 x4Var, Continuation continuation) {
        super(2, continuation);
        this.f318494d = h7Var;
        this.f318495e = y7Var;
        this.f318496f = sq1Var;
        this.f318497g = x4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q7(this.f318494d, this.f318495e, this.f318496f, this.f318497g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q7 q7Var = (q7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        h7 h7Var = this.f318494d;
        MMProcessBar mMProcessBar = h7Var.f318237r;
        kotlin.jvm.internal.o.f(mMProcessBar, "<get-btnProgress>(...)");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(mMProcessBar, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$bindSongItem$4$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean z16 = false;
        mMProcessBar.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(mMProcessBar, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveRequestSongPlayListAdapter$bindSongItem$4$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        WeButton weButton = h7Var.f318230h;
        kotlin.jvm.internal.o.f(weButton, "<get-btnRequestSong>(...)");
        y7 y7Var = this.f318495e;
        y7Var.getClass();
        sq1 sq1Var = this.f318496f;
        boolean z17 = sq1Var.f410098m == 3;
        x4 x4Var = this.f318497g;
        y7Var.G(weButton, z17 && !x4Var.a());
        TextView textView = h7Var.f318238s;
        kotlin.jvm.internal.o.f(textView, "<get-tvHasReqeusted>(...)");
        if ((sq1Var.f410098m == 3) && x4Var.a()) {
            z16 = true;
        }
        y7Var.G(textView, z16);
        return oh5.f0.f319900a;
    }
}
