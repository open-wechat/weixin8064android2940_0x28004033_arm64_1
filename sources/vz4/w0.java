package vz4;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class w0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i8 f387783d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f387784e;

    public w0(i8 i8Var, nx4.c cVar) {
        this.f387783d = i8Var;
        this.f387784e = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        qn4.c cVar = new qn4.c();
        i8 i8Var = this.f387783d;
        String strX1 = i8Var != null ? i8Var.X1() : null;
        boolean z16 = x8.f182599a;
        if (strX1 == null) {
            strX1 = "";
        }
        cVar.fromXml(strX1, true);
        b45.o2.f12231a.a(i8Var != null ? i8Var.V0() : null, i8Var, true);
        this.f387784e.H(true);
    }
}
