package ss1;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes9.dex */
public class j implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ts1.q f358614d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PBool f358615e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f358616f;

    public j(k kVar, ts1.q qVar, PBool pBool, String str) {
        this.f358614d = qVar;
        this.f358615e = pBool;
        this.f358616f = str;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        ts1.q qVar = this.f358614d;
        if (qVar != null) {
            qVar.a();
        }
        if (this.f358615e.value) {
            return;
        }
        vs1.a.b(15, 1502, 1, 2, this.f358616f, "", "");
    }
}
