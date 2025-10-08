package d35;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.h5;
import java.util.ArrayList;
import java.util.HashSet;
import tw4.t6;

/* loaded from: classes.dex */
public final class n3 implements t6 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f207933d;

    public n3(s3 s3Var) {
        this.f207933d = s3Var;
    }

    @Override // tw4.t6
    public void a(String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
    }

    @Override // tw4.t6
    public void c() {
    }

    @Override // tw4.t6
    public void d(String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
    }

    @Override // tw4.t6
    public void f(String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
    }

    @Override // tw4.t6
    public void g(String curText) {
        kotlin.jvm.internal.o.g(curText, "curText");
    }

    @Override // tw4.t6
    public void h(String tag) {
        x25.l0 l0Var;
        kotlin.jvm.internal.o.g(tag, "tag");
        s3 s3Var = this.f207933d;
        s3Var.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11225, 1, 0);
        ft4.f fVarD3 = s3Var.D3();
        if (fVarD3 == null || (l0Var = (x25.l0) fVarD3.getState()) == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(s3Var.getActivity(), "com.tencent.mm.ui.contact.SelectLabelContactUI");
        intent.putExtra("label", tag);
        HashSet hashSet = new HashSet();
        hashSet.addAll(x25.n0.f419624a.a(l0Var.f419610o, l0Var.f419609n, (l0Var.f419605g & 8192) > 0));
        intent.putExtra("always_select_contact", x8.c1(new ArrayList(hashSet), ","));
        if (l0Var.e()) {
            intent.putExtra("list_attr", h5.g(16384, 64, 131072));
            if (l0Var.f419606h == 14) {
                intent.putExtra("max_limit_num", s3Var.getActivity().getIntent().getIntExtra("max_limit_num", Integer.MAX_VALUE));
            }
        } else {
            intent.putExtra("list_attr", 16384);
        }
        s3Var.getActivity().startActivityForResult(intent, 3);
    }

    @Override // tw4.t6
    public void j(boolean z16, int i16) {
    }
}
