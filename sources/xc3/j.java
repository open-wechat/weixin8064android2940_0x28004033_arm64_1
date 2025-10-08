package xc3;

import android.content.Intent;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.normsg.api.AudioModeStatus;
import com.tencent.mm.plugin.normsg.api.CameraStatus;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.pointers.PInt;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public interface j extends bv4.m {
    boolean A3(int i16, byte[] bArr, int i17, int i18, PByteArray pByteArray);

    byte[] D7(long j16, CameraStatus cameraStatus, AudioModeStatus audioModeStatus, long j17, CameraStatus cameraStatus2, AudioModeStatus audioModeStatus2);

    com.tencent.mm.normsg.b D8();

    boolean E4();

    void Fg(String str, MotionEvent motionEvent, boolean z16);

    void G9(String str);

    ArrayList Gb();

    void Gd();

    String Ge();

    void Ha(String str, String str2, String str3, int i16, int i17);

    byte[] J8();

    void M2(long j16);

    byte[] N8();

    byte[] O2(h hVar, i iVar);

    int Og();

    ArrayList Pb(ArrayList arrayList);

    void Q1(String str, int i16);

    byte[] Q2(int i16);

    void R1();

    byte[] S2(byte[] bArr);

    String S3();

    boolean Sd(String str);

    byte[] Ug(String str);

    boolean Va();

    byte[] Vg(int i16);

    boolean W5();

    void W6(String str);

    byte[] a5(int i16);

    byte[] b(int i16, String str, long j16, int i17, String str2);

    String d3(int i16);

    String dg();

    byte[] eg(int i16, ArrayList arrayList, int i17);

    void ff();

    boolean g6();

    void ia(String str, String str2, String str3);

    void j6(int i16, int i17, int i18);

    void jg(k kVar);

    boolean kd();

    void l9(View view, Class cls);

    void la(boolean z16);

    void m7(String str, String str2);

    byte[] mg(String str);

    boolean nb(Object obj, Class cls);

    boolean nd(byte[] bArr, int i16, int i17);

    byte[] ph(String str, boolean z16);

    void q1(long j16);

    String q8();

    void r2(String str, MotionEvent motionEvent);

    String r6(String str);

    byte[] ra(Intent intent);

    String rb();

    void ta(String str);

    String ue(String str);

    boolean uf(Object obj);

    void ug();

    boolean w1(int i16, byte[] bArr, int i17, int i18, PInt pInt, PInt pInt2, PByteArray pByteArray);

    void w5(String str);

    String wa(boolean z16);

    String[] xh(String str);

    void yb(int i16);

    boolean z9();
}
