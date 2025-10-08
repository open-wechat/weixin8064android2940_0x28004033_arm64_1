package rs2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class d0 extends js2.g {

    /* renamed from: q, reason: collision with root package name */
    public fs2.w f349004q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f349005r;

    /* renamed from: s, reason: collision with root package name */
    public CharSequence f349006s;

    /* renamed from: t, reason: collision with root package name */
    public String f349007t;

    /* renamed from: u, reason: collision with root package name */
    public fs2.f f349008u;

    /* renamed from: v, reason: collision with root package name */
    public final c0 f349009v;

    /* renamed from: w, reason: collision with root package name */
    public final b0 f349010w;

    public d0(int i16) {
        super(3, i16);
        this.f349009v = new c0(this);
        this.f349010w = new b0(this);
    }

    @Override // js2.g
    public void a(Context context, js2.e eVar, Object... objArr) {
        boolean z16;
        fs2.w wVar = this.f349004q;
        fs2.f fVar = (fs2.f) wVar.f233155o;
        this.f349008u = fVar;
        if (fVar == null) {
            return;
        }
        String str = fVar.field_title;
        this.f349005r = str;
        this.f349007t = fVar.field_iconPath;
        String str2 = fVar.field_androidUrl;
        int i16 = fVar.field_actionType;
        int i17 = wVar.f233143c;
        boolean z17 = false;
        if (i17 != 1) {
            if (i17 != 2) {
                if (i17 != 3) {
                    if (i17 == 4) {
                        String str3 = fVar.field_tag;
                        this.f349006s = str3;
                        this.f349006s = es2.q.d(fs2.i.a(str3, this.f283907e)).f233078a;
                    }
                    if (this.f283909g == -8 || this.f349004q.f233143c == 4) {
                    }
                    this.f349006s = context.getString(R.string.ffu);
                    return;
                }
                z17 = true;
            }
            z16 = z17;
            z17 = true;
        } else {
            z16 = false;
        }
        this.f349005r = es2.q.d(fs2.i.c(str, this.f283907e, z17, z16)).f233078a;
        if (this.f283909g == -8) {
        }
    }

    @Override // js2.g
    public String d() {
        return this.f349008u.field_title;
    }

    @Override // js2.g
    public int h() {
        return this.f349004q.f233158r;
    }

    @Override // js2.g
    public js2.f i() {
        return this.f349009v;
    }
}
