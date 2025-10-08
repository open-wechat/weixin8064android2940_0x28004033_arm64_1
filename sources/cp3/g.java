package cp3;

import com.tencent.mm.autogen.mmdata.rpt.MultiMessageForwardStruct;

/* loaded from: classes7.dex */
public class g {

    /* renamed from: b, reason: collision with root package name */
    public static g f205235b;

    /* renamed from: a, reason: collision with root package name */
    public final MultiMessageForwardStruct f205236a;

    public g() {
        this.f205236a = null;
        this.f205236a = new MultiMessageForwardStruct();
    }

    public static g a() {
        if (f205235b == null) {
            f205235b = new g();
        }
        return f205235b;
    }

    public boolean b() {
        c(2);
        MultiMessageForwardStruct multiMessageForwardStruct = this.f205236a;
        multiMessageForwardStruct.f56439i = 1L;
        multiMessageForwardStruct.n();
        return multiMessageForwardStruct.k();
    }

    public void c(int i16) {
        MultiMessageForwardStruct multiMessageForwardStruct = this.f205236a;
        multiMessageForwardStruct.f56434d = multiMessageForwardStruct.b("HasConfirmed", i16 + "", true);
    }
}
