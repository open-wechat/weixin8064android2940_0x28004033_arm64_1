package ss1;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes9.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f358606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ts1.q f358607e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f358608f;

    public h(k kVar, PBool pBool, ts1.q qVar, String str) {
        this.f358606d = pBool;
        this.f358607e = qVar;
        this.f358608f = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        PBool pBool = this.f358606d;
        pBool.value = true;
        ts1.q qVar = this.f358607e;
        if (qVar != null) {
            qVar.a();
        }
        pBool.value = true;
        vs1.a.b(15, 1502, 1, 23, this.f358608f, "", "");
    }
}
