package rp3;

import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import p53.s1;

/* loaded from: classes3.dex */
public final class c implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ String f347692a;

    /* renamed from: b */
    public final /* synthetic */ y f347693b;

    /* renamed from: c */
    public final /* synthetic */ String f347694c;

    public c(String str, y yVar, String str2) {
        this.f347692a = str;
        this.f347693b = yVar;
        this.f347694c = str2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        String toUsers;
        if (!z16 || (toUsers = this.f347692a) == null) {
            return;
        }
        y yVar = this.f347693b;
        MMActivity activity = yVar.f347718a;
        if (str == null) {
            str = "";
        }
        yVar.getClass();
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(toUsers, "toUsers");
        String path = this.f347694c;
        kotlin.jvm.internal.o.g(path, "path");
        lq4.b.f299301a.a(toUsers, str, 0);
        ((u5) s1.a()).ya(activity, toUsers, path, 0, "", "", null);
        com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.fw6), null, activity, null, null);
    }
}
