package m44;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import java.util.HashMap;
import tw4.u7;

@cv4.b
/* loaded from: classes7.dex */
public class j2 extends bv4.w implements l44.a0 {
    @Override // l44.a0
    public boolean A2() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "isSysTeenMode not implemented in non-MM process", null);
        return false;
    }

    @Override // l44.a0
    public boolean Aa() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "isEmoticonTeenLimiteReduceEnabled not implemented in non-MM process", null);
        return false;
    }

    @Override // l44.a0
    public void B7(Context context, String str, String str2, String str3, long j16, int i16, boolean z16) {
    }

    @Override // l44.a0
    public void Bc(l44.g0 g0Var) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "unregisterTeenModeDataChangedListener not implemented in non-MM process", null);
    }

    @Override // l44.a0
    public void Cc(l44.g0 g0Var) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "registerTeenModeDataChangedListener not implemented in non-MM process", null);
    }

    @Override // l44.a0
    public int D3() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "getBizAcctOption not implemented in non-MM process", null);
        return 0;
    }

    @Override // l44.a0
    public int De() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "getEmoticonOption not implemented in non-MM process", null);
        return 0;
    }

    @Override // l44.a0
    public void Ee(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "dealAppForeground not implemented in non-MM process", null);
    }

    @Override // l44.a0
    public boolean F1(Activity activity, int i16, int i17, String str, String str2, String str3, String str4, byte[] bArr, com.tencent.mm.ui.widget.dialog.h hVar, DialogInterface.OnDismissListener onDismissListener) {
        return true;
    }

    @Override // l44.a0
    public d3 Hd() {
        return null;
    }

    @Override // l44.a0
    public boolean Id(int i16, String str) {
        return false;
    }

    @Override // l44.a0
    public void K2(Context context) {
    }

    @Override // l44.a0
    public void Kb(Activity activity, int i16, String str, String str2, String str3, String str4) {
    }

    @Override // l44.a0
    public void L4(Context context) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "checkEnterTeenMode not implemented in non-MM process", null);
    }

    @Override // l44.a0
    public void Nf(Context context, String str, String str2, long j16, long j17, String str3, String str4, Boolean bool) {
    }

    @Override // l44.a0
    public boolean O5(Context context, int i16, String str, String str2, String str3, String str4, byte[] bArr, com.tencent.mm.ui.widget.dialog.h hVar) {
        return false;
    }

    @Override // l44.a0
    public int Ob() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "getMiniProgramOption not implemented in non-MM process", null);
        return 0;
    }

    @Override // l44.a0
    public void R4() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "disableTeenMode not implemented in non-MM process", null);
    }

    @Override // l44.a0
    public l44.c Ud(int i16) {
        return null;
    }

    @Override // l44.a0
    public void V2(int i16, l44.d dVar) {
    }

    @Override // l44.a0
    public void Vb(int i16, l44.c cVar) {
    }

    @Override // l44.a0
    public void Wa(String str) {
    }

    @Override // l44.a0
    public int X7() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "getFinderOption not implemented in non-MM process", null);
        return 0;
    }

    @Override // l44.a0
    public void b8(Context context) {
        u7.i(context, context.getString(R.string.f49096jt2), R.raw.icons_outlined_umbrella);
    }

    @Override // l44.a0
    public void d4() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "enableTeenMode not implemented in non-MM process", null);
    }

    @Override // l44.a0
    public void db(int i16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "setScene not implemented in non-MM process", null);
    }

    @Override // l44.a0
    public void fe() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "checkShowOnlyAgeChange not implemented in non-MM process", null);
    }

    @Override // l44.a0
    public void g2(Activity activity, int i16, int i17, String str, String str2, String str3, String str4, boolean z16, l44.z zVar) {
        t1.aa(activity, i16, i17, str, str2, str3, str4, z16, zVar);
    }

    @Override // l44.a0
    public l44.d h9(int i16) {
        return null;
    }

    @Override // l44.a0
    public void he(Context context, int i16, String str, String str2, String str3, String str4) {
    }

    @Override // l44.a0
    public boolean isTeenMode() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "isTeenMode not implemented in non-MM process", null);
        return false;
    }

    @Override // l44.a0
    public int j3(Context context) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "getMinorsModeAgeRange not implemented in non-MM process", null);
        return 0;
    }

    @Override // l44.a0
    public void m(int i16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "report not implemented in non-MM process", null);
    }

    @Override // l44.a0
    public void n9(Context context, String str) {
    }

    @Override // l44.a0
    public void o7() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "notifyTeenModeDataChanged not implemented in non-MM process", null);
    }

    @Override // l44.a0
    public HashMap v7() {
        return null;
    }

    @Override // l44.a0
    public boolean wc() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "isHideTeenModeEntrance not implemented in non-MM process", null);
        return false;
    }

    @Override // l44.a0
    public boolean xc() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TeenModeServiceProxy", "isOpenWithSys not implemented in non-MM process", null);
        return false;
    }

    @Override // l44.a0
    public boolean yd(String str) {
        return false;
    }

    @Override // l44.a0
    public void zb(Activity activity, int i16) {
    }
}
