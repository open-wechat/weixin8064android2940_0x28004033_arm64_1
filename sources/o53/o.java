package o53;

import com.tencent.mm.autogen.mmdata.rpt.OpenIMSucceedContactLogStruct;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes.dex */
public class o implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f316686a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f316687b;

    public o(r rVar, String str, String str2) {
        this.f316686a = str;
        this.f316687b = str2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        OpenIMSucceedContactLogStruct openIMSucceedContactLogStruct = new OpenIMSucceedContactLogStruct();
        openIMSucceedContactLogStruct.p(this.f316686a);
        openIMSucceedContactLogStruct.q(this.f316687b);
        openIMSucceedContactLogStruct.f56878f = 1L;
        openIMSucceedContactLogStruct.f56879g = 1L;
        openIMSucceedContactLogStruct.f56881i = 1L;
        openIMSucceedContactLogStruct.k();
    }
}
