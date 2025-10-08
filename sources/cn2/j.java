package cn2;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f25459d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(t tVar) {
        super(0);
        this.f25459d = tVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        t tVar = this.f25459d;
        String string = tVar.f25479d.getContext().getResources().getString(R.string.d7m);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        arrayList.add(new xb5.c(0, string, false, 4, null));
        ViewGroup viewGroup = tVar.f25479d;
        String string2 = viewGroup.getContext().getResources().getString(R.string.d7j);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        arrayList.add(new xb5.c(8, string2, false, 4, null));
        String string3 = viewGroup.getContext().getResources().getString(R.string.d7f);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        arrayList.add(new xb5.c(1, string3, false, 4, null));
        String string4 = viewGroup.getContext().getResources().getString(R.string.d76);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        arrayList.add(new xb5.c(2, string4, false, 4, null));
        String string5 = viewGroup.getContext().getResources().getString(R.string.d7i);
        kotlin.jvm.internal.o.f(string5, "getString(...)");
        arrayList.add(new xb5.c(3, string5, false, 4, null));
        String string6 = viewGroup.getContext().getResources().getString(R.string.d7k);
        kotlin.jvm.internal.o.f(string6, "getString(...)");
        arrayList.add(new xb5.c(10, string6, false, 4, null));
        String string7 = viewGroup.getContext().getResources().getString(R.string.d7e);
        kotlin.jvm.internal.o.f(string7, "getString(...)");
        arrayList.add(new xb5.c(4, string7, false, 4, null));
        String string8 = viewGroup.getContext().getResources().getString(R.string.d75);
        kotlin.jvm.internal.o.f(string8, "getString(...)");
        arrayList.add(new xb5.c(5, string8, false, 4, null));
        String string9 = viewGroup.getContext().getResources().getString(R.string.d79);
        kotlin.jvm.internal.o.f(string9, "getString(...)");
        arrayList.add(new xb5.c(6, string9, false, 4, null));
        String string10 = viewGroup.getContext().getResources().getString(R.string.d7l);
        kotlin.jvm.internal.o.f(string10, "getString(...)");
        arrayList.add(new xb5.c(7, string10, false, 4, null));
        String string11 = viewGroup.getContext().getResources().getString(R.string.d7r);
        kotlin.jvm.internal.o.f(string11, "getString(...)");
        arrayList.add(new xb5.c(13, string11, false, 4, null));
        String string12 = viewGroup.getContext().getResources().getString(R.string.d77);
        kotlin.jvm.internal.o.f(string12, "getString(...)");
        arrayList.add(new xb5.c(11, string12, false, 4, null));
        String string13 = viewGroup.getContext().getResources().getString(R.string.d7b);
        kotlin.jvm.internal.o.f(string13, "getString(...)");
        arrayList.add(new xb5.c(12, string13, false, 4, null));
        String string14 = viewGroup.getContext().getResources().getString(R.string.d7n);
        kotlin.jvm.internal.o.f(string14, "getString(...)");
        arrayList.add(new xb5.c(9, string14, false, 4, null));
        return arrayList;
    }
}
