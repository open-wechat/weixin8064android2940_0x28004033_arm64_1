package xg0;

import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Constructor;

/* loaded from: classes12.dex */
public class e {

    /* renamed from: s, reason: collision with root package name */
    public static final f f423325s = new f(3);

    /* renamed from: t, reason: collision with root package name */
    public static final SpannableString f423326t = new SpannableString("");

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f423327a = null;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f423328b = null;

    /* renamed from: c, reason: collision with root package name */
    public int f423329c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f423330d = 0;

    /* renamed from: e, reason: collision with root package name */
    public TextPaint f423331e = null;

    /* renamed from: f, reason: collision with root package name */
    public int f423332f = 0;

    /* renamed from: g, reason: collision with root package name */
    public Layout.Alignment f423333g = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: h, reason: collision with root package name */
    public int f423334h = 51;

    /* renamed from: i, reason: collision with root package name */
    public TextUtils.TruncateAt f423335i = null;

    /* renamed from: j, reason: collision with root package name */
    public int f423336j = -1;

    /* renamed from: k, reason: collision with root package name */
    public int f423337k = Integer.MAX_VALUE;

    /* renamed from: l, reason: collision with root package name */
    public TextDirectionHeuristic f423338l = null;

    /* renamed from: m, reason: collision with root package name */
    public float f423339m = 0.0f;

    /* renamed from: n, reason: collision with root package name */
    public float f423340n = 1.1f;

    /* renamed from: o, reason: collision with root package name */
    public boolean f423341o = false;

    /* renamed from: p, reason: collision with root package name */
    public int f423342p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f423343q = -1;

    /* renamed from: r, reason: collision with root package name */
    public InputFilter.LengthFilter f423344r = null;

    public static e c() {
        e eVar;
        f fVar = f423325s;
        synchronized (fVar.f423347c) {
            int i16 = fVar.f423346b;
            eVar = null;
            if (i16 > 0) {
                int i17 = i16 - 1;
                e[] eVarArr = fVar.f423345a;
                e eVar2 = eVarArr[i17];
                eVarArr[i17] = null;
                fVar.f423346b = i17;
                eVar = eVar2;
            }
        }
        return eVar == null ? new e() : eVar;
    }

    public static e d(CharSequence charSequence, int i16, yg0.a aVar) {
        if (charSequence == null) {
            charSequence = "";
        }
        int length = charSequence.length();
        e eVarC = c();
        eVarC.f423327a = charSequence.toString();
        eVarC.f423328b = charSequence;
        eVarC.f423329c = 0;
        eVarC.f423330d = length;
        eVarC.f423332f = i16;
        eVarC.f423331e = new TextPaint();
        int i17 = aVar.f436568a;
        if (i17 != -1 && i17 >= 0) {
            eVarC.f423337k = i17;
        }
        int i18 = aVar.f436570c;
        if (i18 != -1 && i18 >= 0) {
            eVarC.f423342p = i18;
            eVarC.f423344r = new InputFilter.LengthFilter(eVarC.f423342p);
        }
        Layout.Alignment alignment = aVar.f436572e;
        if (alignment != null) {
            eVarC.f423333g = alignment;
        }
        TextUtils.TruncateAt truncateAt = aVar.f436573f;
        if (truncateAt != null) {
            eVarC.f423335i = truncateAt;
        }
        eVarC.f423334h = aVar.f436574g;
        int i19 = aVar.f436575h;
        if (i19 != -1 && i19 >= 0) {
            eVarC.f423336j = i19;
        }
        float f16 = aVar.f436576i;
        float f17 = aVar.f436577j;
        eVarC.f423339m = f16;
        eVarC.f423340n = f17;
        eVarC.f423341o = false;
        float f18 = aVar.f436579l;
        if (f18 != -1.0f) {
            eVarC.f423331e.setTextSize(f18);
        }
        int i26 = aVar.f436580m;
        if (i26 != -1) {
            eVarC.f423331e.setColor(i26);
        }
        int i27 = aVar.f436581n;
        if (i27 != -1) {
            eVarC.f423331e.linkColor = i27;
        }
        TextPaint textPaint = aVar.f436571d;
        if (textPaint != null) {
            eVarC.f423331e = textPaint;
        }
        int i28 = aVar.f436582o;
        if (i28 >= 0 && i28 >= 0) {
            eVarC.f423343q = i28;
        }
        return eVarC;
    }

    public g a() {
        int i16;
        int i17;
        StaticLayout staticLayoutB;
        InputFilter.LengthFilter lengthFilter;
        TextUtils.TruncateAt truncateAt = this.f423335i;
        if (truncateAt == null || (i16 = this.f423336j) <= 0) {
            i16 = this.f423332f;
        }
        if (truncateAt == null && this.f423337k == 1) {
            this.f423335i = TextUtils.TruncateAt.END;
        }
        if (this.f423342p > 0 && (lengthFilter = this.f423344r) != null) {
            CharSequence charSequence = this.f423328b;
            CharSequence charSequenceFilter = lengthFilter.filter(charSequence, 0, charSequence.length(), f423326t, 0, 0);
            if (charSequenceFilter != null) {
                this.f423328b = charSequenceFilter;
                if (this.f423330d > charSequenceFilter.length()) {
                    this.f423330d = this.f423328b.length();
                }
            }
        }
        Layout.Alignment alignment = this.f423333g;
        Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
        if (alignment == alignment2) {
            int i18 = this.f423334h & 8388615;
            if (i18 == 1) {
                this.f423333g = Layout.Alignment.ALIGN_CENTER;
            } else if (i18 == 3 || (i18 != 5 && (i18 == 8388611 || i18 != 8388613))) {
                this.f423333g = alignment2;
            } else {
                this.f423333g = Layout.Alignment.ALIGN_OPPOSITE;
            }
        }
        this.f423331e.setAntiAlias(true);
        boolean z16 = false;
        boolean z17 = (this.f423338l == null || (eo.h.c(18) && this.f423338l == TextDirectionHeuristics.FIRSTSTRONG_LTR)) && ((i17 = this.f423337k) == Integer.MAX_VALUE || i17 == -1);
        try {
            staticLayoutB = b(this.f423328b, z17, i16, this.f423343q);
        } catch (Exception e16) {
            m2.j("StaticTextView.StaticLayoutBuilder", "build static layout error: %s", e16.getMessage());
            StaticLayout staticLayoutB2 = null;
            int i19 = 0;
            while (i19 < 3) {
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f423328b);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), MetricAffectingSpan.class);
                    if (metricAffectingSpanArr == null || metricAffectingSpanArr.length <= 0) {
                        i19 = 100;
                    } else {
                        spannableStringBuilder.insert(spannableStringBuilder.getSpanStart(metricAffectingSpanArr[0]) - 1, (CharSequence) " ");
                        i19++;
                    }
                    this.f423328b = spannableStringBuilder;
                    staticLayoutB2 = b(spannableStringBuilder, z17, i16, this.f423343q);
                    m2.j("StaticTextView.StaticLayoutBuilder", "fix from build static layout, fixCount: %s", Integer.valueOf(i19));
                    break;
                } catch (Exception e17) {
                    m2.j("StaticTextView.StaticLayoutBuilder", "fix, build static layout error: %s, fixCount: %s", e17.getMessage(), Integer.valueOf(i19));
                }
            }
            staticLayoutB = staticLayoutB2;
        }
        if (staticLayoutB == null) {
            String string = this.f423328b.toString();
            this.f423328b = string;
            staticLayoutB = b(string, z17, i16, this.f423343q);
        }
        g gVar = new g(staticLayoutB);
        gVar.f423351d = this.f423327a;
        gVar.f423352e = this.f423328b;
        gVar.f423350c = this.f423342p;
        gVar.f423349b = this.f423337k;
        gVar.f423354g = this.f423333g;
        gVar.f423355h = this.f423335i;
        gVar.f423353f = this.f423331e;
        gVar.f423356i = this.f423334h;
        gVar.f423357j = this.f423343q;
        f fVar = f423325s;
        synchronized (fVar.f423347c) {
            int i26 = 0;
            while (true) {
                if (i26 >= fVar.f423346b) {
                    break;
                }
                if (fVar.f423345a[i26] == this) {
                    z16 = true;
                    break;
                }
                i26++;
            }
            if (z16) {
                throw new IllegalStateException("Already in the pool!");
            }
            e();
            int i27 = fVar.f423346b;
            e[] eVarArr = fVar.f423345a;
            if (i27 < eVarArr.length) {
                eVarArr[i27] = this;
                fVar.f423346b = i27 + 1;
            }
        }
        return gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r36v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r36v1 */
    /* JADX WARN: Type inference failed for: r36v2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public final StaticLayout b(CharSequence charSequence, boolean z16, int i16, int i17) {
        Object obj;
        Object obj2;
        int i18;
        TextUtils.TruncateAt truncateAt;
        Constructor constructor;
        if (i17 >= 0) {
            return StaticLayout.Builder.obtain(charSequence, this.f423329c, this.f423330d, this.f423331e, this.f423332f).setAlignment(this.f423333g).setTextDirection(TextDirectionHeuristics.FIRSTSTRONG_LTR).setLineSpacing(this.f423339m, this.f423340n).setIncludePad(this.f423341o).setEllipsize(this.f423335i).setEllipsizedWidth(i16).setBreakStrategy(i17).setMaxLines(Integer.MAX_VALUE).build();
        }
        if (z16 != 0) {
            return new StaticLayout(charSequence, this.f423329c, this.f423330d, this.f423331e, this.f423332f, this.f423333g, this.f423340n, this.f423339m, this.f423341o, this.f423335i, i16);
        }
        if (this.f423338l == null) {
            this.f423338l = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        int i19 = this.f423329c;
        int i26 = this.f423330d;
        TextPaint textPaint = this.f423331e;
        int i27 = this.f423332f;
        Layout.Alignment alignment = this.f423333g;
        TextDirectionHeuristic textDirectionHeuristic = this.f423338l;
        float f16 = this.f423340n;
        float f17 = this.f423339m;
        boolean z17 = this.f423341o;
        TextUtils.TruncateAt truncateAt2 = this.f423335i;
        int i28 = this.f423337k;
        synchronized (zg0.a.class) {
            try {
                try {
                    synchronized (zg0.a.class) {
                        try {
                            obj = zg0.a.f444631b;
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        try {
                            if (obj == null) {
                                try {
                                    try {
                                        obj = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                                        zg0.a.f444631b = obj;
                                    } catch (ClassNotFoundException e16) {
                                        e = e16;
                                        m2.n("StaticTextView.StaticLayoutWithMaxLines", e, "TextDirectionHeuristic class not found.", new Object[0]);
                                        m2.s("StaticTextView.StaticLayoutWithMaxLines", "#tryGetTextDirection fail, error: " + e.getMessage(), null);
                                        throw new RuntimeException(e);
                                    } catch (IllegalAccessException e17) {
                                        e = e17;
                                        m2.n("StaticTextView.StaticLayoutWithMaxLines", e, "TextDirectionHeuristics.FIRSTSTRONG_LTR not accessible.", new Object[0]);
                                        m2.s("StaticTextView.StaticLayoutWithMaxLines", "#tryGetTextDirection fail, error: " + e.getMessage(), null);
                                        throw new RuntimeException(e);
                                    }
                                } catch (NoSuchFieldException e18) {
                                    e = e18;
                                    m2.n("StaticTextView.StaticLayoutWithMaxLines", e, "TextDirectionHeuristics.FIRSTSTRONG_LTR not found.", new Object[0]);
                                    m2.s("StaticTextView.StaticLayoutWithMaxLines", "#tryGetTextDirection fail, error: " + e.getMessage(), null);
                                    throw new RuntimeException(e);
                                } catch (Throwable th7) {
                                    e = th7;
                                    m2.n("StaticTextView.StaticLayoutWithMaxLines", e, "Other error.", new Object[0]);
                                    m2.s("StaticTextView.StaticLayoutWithMaxLines", "#tryGetTextDirection fail, error: " + e.getMessage(), null);
                                    throw new RuntimeException(e);
                                }
                            }
                            obj2 = obj;
                            synchronized (zg0.a.class) {
                                Constructor constructor2 = zg0.a.f444630a;
                                if (constructor2 != null) {
                                    constructor = constructor2;
                                    truncateAt = truncateAt2;
                                    i18 = i28;
                                } else {
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        truncateAt = truncateAt2;
                                        i18 = i28;
                                    } else {
                                        i18 = i28;
                                        try {
                                            Class cls = Integer.TYPE;
                                            Class cls2 = Float.TYPE;
                                            Constructor declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
                                            zg0.a.f444630a = declaredConstructor;
                                            declaredConstructor.setAccessible(true);
                                            truncateAt = truncateAt2;
                                            e = null;
                                        } catch (ClassNotFoundException e19) {
                                            e = e19;
                                            truncateAt = truncateAt2;
                                            m2.n("StaticTextView.StaticLayoutWithMaxLines", e, "TextDirectionHeuristic class not found.", new Object[0]);
                                        } catch (NoSuchMethodException e26) {
                                            e = e26;
                                            truncateAt = truncateAt2;
                                            m2.n("StaticTextView.StaticLayoutWithMaxLines", e, "StaticLayout constructor with max lines not found.", new Object[0]);
                                        } catch (Throwable th8) {
                                            e = th8;
                                            truncateAt = truncateAt2;
                                            m2.n("StaticTextView.StaticLayoutWithMaxLines", e, "Other error.", new Object[0]);
                                        }
                                        if (e != null) {
                                            m2.s("StaticTextView.StaticLayoutWithMaxLines", "create StaticLayout constructor fail: " + e.getMessage(), null);
                                            m2.s("StaticTextView.StaticLayoutWithMaxLines", "use builtin StaticLayout.Builder as fallback!", null);
                                        } else {
                                            constructor = zg0.a.f444630a;
                                        }
                                    }
                                    constructor = null;
                                }
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            throw th;
                        }
                    }
                    if (constructor == null) {
                        return StaticLayout.Builder.obtain(charSequence, i19, i26, textPaint, i27).setAlignment(alignment).setTextDirection((TextDirectionHeuristic) obj2).setLineSpacing(f17, f16).setIncludePad(z17).setEllipsizedWidth(i16).setEllipsize(truncateAt).setMaxLines(i18).build();
                    }
                    return (StaticLayout) constructor.newInstance(charSequence, Integer.valueOf(i19), Integer.valueOf(i26), textPaint, Integer.valueOf(i27), alignment, textDirectionHeuristic, Float.valueOf(f16), Float.valueOf(f17), Boolean.valueOf(z17), truncateAt, Integer.valueOf(i16), Integer.valueOf(i18));
                } catch (Exception e27) {
                    e = e27;
                    z16 = "Error creating StaticLayout with max lines: ";
                    throw new IllegalStateException(z16 + e.getCause());
                }
            } catch (Exception e28) {
                e = e28;
                throw new IllegalStateException(z16 + e.getCause());
            }
        }
    }

    public void e() {
        this.f423327a = null;
        this.f423328b = null;
        this.f423329c = 0;
        this.f423330d = 0;
        this.f423331e = new TextPaint();
        this.f423332f = 0;
        this.f423333g = Layout.Alignment.ALIGN_NORMAL;
        this.f423334h = 51;
        this.f423335i = null;
        this.f423336j = 0;
        this.f423337k = Integer.MAX_VALUE;
        this.f423338l = null;
        this.f423339m = 0.0f;
        this.f423340n = 1.0f;
        this.f423341o = false;
        this.f423342p = 0;
        this.f423344r = null;
        this.f423343q = -1;
    }
}
