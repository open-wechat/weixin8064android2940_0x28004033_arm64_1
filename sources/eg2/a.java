package eg2;

import androidx.fragment.app.Fragment;
import bg2.v0;
import com.tencent.mm.ui.MMActivity;
import kotlin.jvm.internal.o;
import wq4.al2;
import wq4.i52;

/* loaded from: classes9.dex */
public final class a extends v0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MMActivity activity, Fragment fragment, al2 contextObj, i52 i52Var) {
        super(activity, contextObj, "", null);
        o.g(activity, "activity");
        o.g(fragment, "fragment");
        o.g(contextObj, "contextObj");
        this.f15647m = fragment;
        this.f15648n = i52Var;
    }

    @Override // bg2.c
    public int getCommentScene() {
        return this.f15642e.getInteger(5);
    }

    @Override // bg2.v0
    public int s() {
        i52 i52Var = this.f15648n;
        return (i52Var != null ? i52Var.getInteger(0) : 0) + 15;
    }

    @Override // bg2.v0
    public int v() {
        i52 i52Var = this.f15648n;
        return (i52Var != null ? i52Var.getInteger(0) : 0) + 1001;
    }
}
