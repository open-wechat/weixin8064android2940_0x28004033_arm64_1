package l44;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.storage.d3;
import java.util.HashMap;

/* loaded from: classes7.dex */
public interface a0 extends bv4.m {
    static a0 getService() {
        return (a0) n0.c(a0.class);
    }

    boolean A2();

    boolean Aa();

    void B7(Context context, String str, String str2, String str3, long j16, int i16, boolean z16);

    void Bc(g0 g0Var);

    void Cc(g0 g0Var);

    int D3();

    int De();

    void Ee(boolean z16);

    boolean F1(Activity activity, int i16, int i17, String str, String str2, String str3, String str4, byte[] bArr, com.tencent.mm.ui.widget.dialog.h hVar, DialogInterface.OnDismissListener onDismissListener);

    d3 Hd();

    boolean Id(int i16, String str);

    void K2(Context context);

    void Kb(Activity activity, int i16, String str, String str2, String str3, String str4);

    void L4(Context context);

    void Nf(Context context, String str, String str2, long j16, long j17, String str3, String str4, Boolean bool);

    boolean O5(Context context, int i16, String str, String str2, String str3, String str4, byte[] bArr, com.tencent.mm.ui.widget.dialog.h hVar);

    int Ob();

    void R4();

    c Ud(int i16);

    void V2(int i16, d dVar);

    void Vb(int i16, c cVar);

    void Wa(String str);

    int X7();

    void b8(Context context);

    void d4();

    void db(int i16);

    void fe();

    void g2(Activity activity, int i16, int i17, String str, String str2, String str3, String str4, boolean z16, z zVar);

    d h9(int i16);

    void he(Context context, int i16, String str, String str2, String str3, String str4);

    boolean isTeenMode();

    int j3(Context context);

    void m(int i16);

    void n9(Context context, String str);

    void o7();

    HashMap v7();

    boolean wc();

    boolean xc();

    boolean yd(String str);

    void zb(Activity activity, int i16);
}
