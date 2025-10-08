package g4;

import android.view.ViewGroup;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class u1 implements vk5.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f235953a;

    public u1(ViewGroup viewGroup) {
        this.f235953a = viewGroup;
    }

    @Override // vk5.l
    public Iterator iterator() {
        return new w1(this.f235953a);
    }
}
