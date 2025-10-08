package xc3;

import android.content.Intent;
import android.view.MotionEvent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.normsg.api.AudioModeStatus;
import com.tencent.mm.plugin.normsg.api.CameraStatus;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public enum r implements j {
    INSTANCE;

    @Override // xc3.j
    public boolean A3(int i16, byte[] bArr, int i17, int i18, PByteArray pByteArray) {
        return ((j) n0.c(j.class)).A3(i16, bArr, i17, i18, pByteArray);
    }

    @Override // xc3.j
    public byte[] D7(long j16, CameraStatus cameraStatus, AudioModeStatus audioModeStatus, long j17, CameraStatus cameraStatus2, AudioModeStatus audioModeStatus2) {
        return ((j) n0.c(j.class)).D7(j16, cameraStatus, audioModeStatus, j17, cameraStatus2, audioModeStatus2);
    }

    @Override // xc3.j
    public com.tencent.mm.normsg.b D8() {
        return ((j) n0.c(j.class)).D8();
    }

    @Override // xc3.j
    public boolean E4() {
        return ((j) n0.c(j.class)).E4();
    }

    @Override // xc3.j
    public void Fg(String str, MotionEvent motionEvent, boolean z16) {
        ((j) n0.c(j.class)).Fg(str, motionEvent, z16);
    }

    @Override // xc3.j
    public void G9(String str) {
        ((j) n0.c(j.class)).G9(str);
    }

    @Override // xc3.j
    public ArrayList Gb() {
        return ((j) n0.c(j.class)).Gb();
    }

    @Override // xc3.j
    public void Gd() {
        ((j) n0.c(j.class)).Gd();
    }

    @Override // xc3.j
    public String Ge() {
        return ((j) n0.c(j.class)).Ge();
    }

    @Override // xc3.j
    public void Ha(String str, String str2, String str3, int i16, int i17) {
        ((j) n0.c(j.class)).Ha(str, str2, str3, i16, i17);
    }

    @Override // xc3.j
    public byte[] J8() {
        return ((j) n0.c(j.class)).J8();
    }

    @Override // xc3.j
    public void M2(long j16) {
        ((j) n0.c(j.class)).M2(j16);
    }

    @Override // xc3.j
    public byte[] N8() {
        return ((j) n0.c(j.class)).N8();
    }

    @Override // xc3.j
    public byte[] O2(h hVar, i iVar) {
        return ((j) n0.c(j.class)).O2(hVar, iVar);
    }

    @Override // xc3.j
    public int Og() {
        return ((j) n0.c(j.class)).Og();
    }

    @Override // xc3.j
    public ArrayList Pb(ArrayList arrayList) {
        return ((j) n0.c(j.class)).Pb(arrayList);
    }

    @Override // xc3.j
    public void Q1(String str, int i16) {
        ((j) n0.c(j.class)).Q1(str, i16);
    }

    @Override // xc3.j
    public byte[] Q2(int i16) {
        return ((j) n0.c(j.class)).Q2(i16);
    }

    @Override // xc3.j
    public void R1() {
        ((j) n0.c(j.class)).R1();
    }

    @Override // xc3.j
    public byte[] S2(byte[] bArr) {
        return ((j) n0.c(j.class)).S2(bArr);
    }

    @Override // xc3.j
    public String S3() {
        return ((j) n0.c(j.class)).S3();
    }

    @Override // xc3.j
    public boolean Sd(String str) {
        return ((j) n0.c(j.class)).Sd(str);
    }

    @Override // xc3.j
    public byte[] Ug(String str) {
        return ((j) n0.c(j.class)).Ug(str);
    }

    @Override // xc3.j
    public boolean Va() {
        try {
            ((j) n0.c(j.class)).Va();
            return false;
        } catch (Throwable th6) {
            m2.e("MicroMsg.NormsgSource", "call dscflm failed: " + th6, null);
            return false;
        }
    }

    @Override // xc3.j
    public byte[] Vg(int i16) {
        return ((j) n0.c(j.class)).Vg(i16);
    }

    @Override // xc3.j
    public boolean W5() {
        return ((j) n0.c(j.class)).W5();
    }

    @Override // xc3.j
    public void W6(String str) {
        ((j) n0.c(j.class)).W6(str);
    }

    @Override // xc3.j
    public byte[] a5(int i16) {
        return ((j) n0.c(j.class)).a5(i16);
    }

    @Override // xc3.j
    public byte[] b(int i16, String str, long j16, int i17, String str2) {
        return ((j) n0.c(j.class)).b(i16, str, j16, i17, str2);
    }

    @Override // xc3.j
    public String d3(int i16) {
        return ((j) n0.c(j.class)).d3(i16);
    }

    @Override // xc3.j
    public String dg() {
        return ((j) n0.c(j.class)).dg();
    }

    @Override // xc3.j
    public byte[] eg(int i16, ArrayList arrayList, int i17) {
        return ((j) n0.c(j.class)).eg(i16, arrayList, i17);
    }

    @Override // xc3.j
    public void ff() {
        ((j) n0.c(j.class)).ff();
    }

    @Override // xc3.j
    public boolean g6() {
        return ((j) n0.c(j.class)).g6();
    }

    @Override // xc3.j
    public void ia(String str, String str2, String str3) {
        ((j) n0.c(j.class)).ia(str, str2, str3);
    }

    @Override // xc3.j
    public void j6(int i16, int i17, int i18) {
        ((j) n0.c(j.class)).j6(i16, i17, i18);
    }

    @Override // xc3.j
    public void jg(k kVar) {
        ((j) n0.c(j.class)).jg(kVar);
    }

    @Override // xc3.j
    public boolean kd() {
        return ((j) n0.c(j.class)).kd();
    }

    public byte[] l() {
        return ((j) n0.c(j.class)).a5(0);
    }

    @Override // xc3.j
    public void l9(View view, Class cls) {
        ((j) n0.c(j.class)).l9(view, cls);
    }

    @Override // xc3.j
    public void la(boolean z16) {
        ((j) n0.c(j.class)).la(z16);
    }

    @Override // xc3.j
    public void m7(String str, String str2) {
        ((j) n0.c(j.class)).m7(str, str2);
    }

    @Override // xc3.j
    public byte[] mg(String str) {
        return ((j) n0.c(j.class)).mg(str);
    }

    @Override // xc3.j
    public boolean nb(Object obj, Class cls) {
        return ((j) n0.c(j.class)).nb(obj, cls);
    }

    @Override // xc3.j
    public boolean nd(byte[] bArr, int i16, int i17) {
        return ((j) n0.c(j.class)).nd(bArr, i16, i17);
    }

    @Override // xc3.j
    public byte[] ph(String str, boolean z16) {
        return ((j) n0.c(j.class)).ph(str, z16);
    }

    @Override // xc3.j
    public void q1(long j16) {
        ((j) n0.c(j.class)).q1(j16);
    }

    @Override // xc3.j
    public String q8() {
        return ((j) n0.c(j.class)).q8();
    }

    @Override // xc3.j
    public void r2(String str, MotionEvent motionEvent) {
        ((j) n0.c(j.class)).r2(str, motionEvent);
    }

    @Override // xc3.j
    public String r6(String str) {
        return ((j) n0.c(j.class)).r6(str);
    }

    @Override // xc3.j
    public byte[] ra(Intent intent) {
        return ((j) n0.c(j.class)).ra(intent);
    }

    @Override // xc3.j
    public String rb() {
        return ((j) n0.c(j.class)).rb();
    }

    @Override // xc3.j
    public void ta(String str) {
        ((j) n0.c(j.class)).ta(str);
    }

    @Override // xc3.j
    public String ue(String str) {
        return ((j) n0.c(j.class)).ue(str);
    }

    @Override // xc3.j
    public boolean uf(Object obj) {
        return ((j) n0.c(j.class)).uf(obj);
    }

    @Override // xc3.j
    public void ug() {
        try {
            ((j) n0.c(j.class)).ug();
        } catch (Throwable th6) {
            m2.e("MicroMsg.NormsgSource", "call csdfpa failed: " + th6, null);
        }
    }

    @Override // xc3.j
    public boolean w1(int i16, byte[] bArr, int i17, int i18, PInt pInt, PInt pInt2, PByteArray pByteArray) {
        return ((j) n0.c(j.class)).w1(i16, bArr, i17, i18, pInt, pInt2, pByteArray);
    }

    @Override // xc3.j
    public void w5(String str) {
        ((j) n0.c(j.class)).w5(str);
    }

    @Override // xc3.j
    public String wa(boolean z16) {
        return ((j) n0.c(j.class)).wa(z16);
    }

    @Override // xc3.j
    public String[] xh(String str) {
        return ((j) n0.c(j.class)).xh(str);
    }

    @Override // xc3.j
    public void yb(int i16) {
        ((j) n0.c(j.class)).yb(i16);
    }

    @Override // xc3.j
    public boolean z9() {
        return ((j) n0.c(j.class)).z9();
    }
}
