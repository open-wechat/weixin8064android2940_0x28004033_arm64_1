package rp3;

import android.content.Intent;
import oh5.f0;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f347717d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar) {
        super(1);
        this.f347717d = yVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Intent intent = new Intent();
        intent.putExtra("Ksnsupload_source", 1);
        intent.putExtra("need_result", true);
        intent.putExtra("Ksnsupload_type", 0);
        intent.putExtra("sns_kemdia_path", it);
        oq4.l.n(this.f347717d.f347718a, "sns", ".ui.SnsUploadUI", intent, 2);
        return f0.f319900a;
    }
}
