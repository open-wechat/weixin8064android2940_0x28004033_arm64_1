package wm;

import androidx.recyclerview.widget.c2;
import ht4.o0;
import ht4.u0;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class a extends c2 implements o0 {

    /* renamed from: d, reason: collision with root package name */
    public di5.a f393482d;

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        di5.a aVar;
        if (!x(str, u0Var) || (aVar = this.f393482d) == null) {
            return;
        }
        aVar.invoke();
    }

    public abstract List v();

    public abstract void w(boolean z16, List list);

    public abstract boolean x(String str, u0 u0Var);
}
