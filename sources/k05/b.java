package k05;

import com.tencent.mm.storage.p3;
import com.tencent.mm.ui.conversation.v8;
import rd5.t0;

/* loaded from: classes7.dex */
public class b extends v8 {

    /* renamed from: a */
    public final /* synthetic */ p3 f285509a;

    /* renamed from: b */
    public final /* synthetic */ boolean f285510b;

    /* renamed from: c */
    public final /* synthetic */ String f285511c;

    /* renamed from: d */
    public final /* synthetic */ long f285512d;

    public b(c cVar, p3 p3Var, boolean z16, String str, long j16) {
        this.f285509a = p3Var;
        this.f285510b = z16;
        this.f285511c = str;
        this.f285512d = j16;
    }

    @Override // com.tencent.mm.ui.conversation.v8, com.tencent.mm.ui.conversation.w8
    public void b(long j16) {
        ((t0) t0.f344539d).h(new a(this, j16), "refresh_box_conv_time");
    }
}
