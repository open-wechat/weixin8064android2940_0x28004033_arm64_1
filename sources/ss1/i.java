package ss1;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes9.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ts1.q f358611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PBool f358612e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f358613f;

    public i(k kVar, ts1.q qVar, PBool pBool, String str) {
        this.f358611d = qVar;
        this.f358612e = pBool;
        this.f358613f = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ts1.q qVar = this.f358611d;
        if (qVar != null) {
            qVar.a();
        }
        this.f358612e.value = true;
        vs1.a.b(15, 1502, 1, 3, this.f358613f, "", "");
    }
}
