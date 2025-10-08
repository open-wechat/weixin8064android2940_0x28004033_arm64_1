package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class a3 implements vt0.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f11965a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f11966b;

    public a3(SelectConversationUI selectConversationUI, Intent intent) {
        this.f11966b = selectConversationUI;
        this.f11965a = intent;
    }

    @Override // vt0.m0
    public void a(boolean z16) {
    }

    @Override // vt0.m0
    public void b() {
        this.f11965a.putExtra("KShowTodoIntroduceView", 1);
        o7.b(this.f11966b, null);
    }
}
