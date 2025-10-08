package fs2;

import android.text.TextPaint;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public class i {

    /* renamed from: a */
    public CharSequence f233066a;

    /* renamed from: b */
    public q f233067b;

    /* renamed from: c */
    public boolean f233068c;

    /* renamed from: d */
    public boolean f233069d;

    /* renamed from: g */
    public float f233072g;

    /* renamed from: h */
    public TextPaint f233073h;

    /* renamed from: e */
    public g f233070e = g.Foreground;

    /* renamed from: f */
    public int f233071f = a3.f181960a.getResources().getColor(R.color.m);

    /* renamed from: i */
    public CharSequence f233074i = "";

    /* renamed from: j */
    public CharSequence f233075j = "";

    /* renamed from: k */
    public String f233076k = "";

    /* renamed from: l */
    public String f233077l = "";

    public static final i a(CharSequence charSequence, q qVar) {
        i iVar = new i();
        iVar.f233066a = charSequence;
        iVar.f233067b = qVar;
        return iVar;
    }

    public static final i b(CharSequence charSequence, q qVar, float f16, TextPaint textPaint) {
        return d(charSequence, qVar, false, false, f16, textPaint);
    }

    public static final i c(CharSequence charSequence, q qVar, boolean z16, boolean z17) {
        return d(charSequence, qVar, z16, z17, 0.0f, null);
    }

    public static final i d(CharSequence charSequence, q qVar, boolean z16, boolean z17, float f16, TextPaint textPaint) {
        i iVar = new i();
        iVar.f233066a = charSequence;
        iVar.f233067b = qVar;
        iVar.f233068c = z16;
        iVar.f233069d = z17;
        iVar.f233072g = f16;
        iVar.f233073h = textPaint;
        return iVar;
    }

    public static final i e(CharSequence charSequence, String str, boolean z16, boolean z17) {
        i iVar = new i();
        iVar.f233066a = charSequence;
        iVar.f233067b = q.b(str, false);
        iVar.f233068c = z16;
        iVar.f233069d = z17;
        return iVar;
    }
}
