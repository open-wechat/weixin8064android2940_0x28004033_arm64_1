package v05;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import f4.h;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class d extends SpannableStringBuilder {

    /* renamed from: d, reason: collision with root package name */
    public final Class f377746d;

    /* renamed from: e, reason: collision with root package name */
    public final List f377747e;

    public d(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f377747e = new ArrayList();
        h.d(cls, "watcherClass must not be null");
        this.f377746d = cls;
    }

    public final void a() {
        int i16 = 0;
        while (true) {
            List list = this.f377747e;
            if (i16 >= ((ArrayList) list).size()) {
                return;
            }
            ((c) ((ArrayList) list).get(i16)).f377745e.incrementAndGet();
            i16++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    public final c b(Object obj) {
        int i16 = 0;
        while (true) {
            List list = this.f377747e;
            if (i16 >= list.size()) {
                return null;
            }
            c cVar = (c) list.get(i16);
            if (cVar.f377744d == obj) {
                return cVar;
            }
            i16++;
        }
    }

    public final boolean c(Object obj) {
        if (obj != null) {
            return this.f377746d == obj.getClass();
        }
        return false;
    }

    public final void d() {
        int i16 = 0;
        while (true) {
            List list = this.f377747e;
            if (i16 >= ((ArrayList) list).size()) {
                return;
            }
            ((c) ((ArrayList) list).get(i16)).f377745e.decrementAndGet();
            i16++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public Editable delete(int i16, int i17) {
        super.delete(i16, i17);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanEnd(Object obj) {
        c cVarB;
        if (c(obj) && (cVarB = b(obj)) != null) {
            obj = cVarB;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanFlags(Object obj) {
        c cVarB;
        if (c(obj) && (cVarB = b(obj)) != null) {
            obj = cVarB;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanStart(Object obj) {
        c cVarB;
        if (c(obj) && (cVarB = b(obj)) != null) {
            obj = cVarB;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public Object[] getSpans(int i16, int i17, Class cls) {
        if (!(this.f377746d == cls)) {
            return super.getSpans(i16, i17, cls);
        }
        c[] cVarArr = (c[]) super.getSpans(i16, i17, c.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, cVarArr.length);
        for (int i18 = 0; i18 < cVarArr.length; i18++) {
            objArr[i18] = cVarArr[i18].f377744d;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public Editable insert(int i16, CharSequence charSequence) {
        super.insert(i16, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int nextSpanTransition(int i16, int i17, Class cls) {
        if (this.f377746d == cls) {
            cls = c.class;
        }
        return super.nextSpanTransition(i16, i17, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void removeSpan(Object obj) {
        c cVarB;
        if (c(obj)) {
            cVarB = b(obj);
            if (cVarB != null) {
                obj = cVarB;
            }
        } else {
            cVarB = null;
        }
        super.removeSpan(obj);
        if (cVarB != null) {
            ((ArrayList) this.f377747e).remove(cVarB);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public /* bridge */ /* synthetic */ Editable replace(int i16, int i17, CharSequence charSequence) {
        replace(i16, i17, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(Object obj, int i16, int i17, int i18) {
        if (c(obj)) {
            c cVar = new c(obj);
            ((ArrayList) this.f377747e).add(cVar);
            obj = cVar;
        }
        super.setSpan(obj, i16, i17, i18);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public CharSequence subSequence(int i16, int i17) {
        return new d(this.f377746d, this, i16, i17);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder delete(int i16, int i17) {
        super.delete(i16, i17);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder insert(int i16, CharSequence charSequence) {
        super.insert(i16, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public /* bridge */ /* synthetic */ Editable replace(int i16, int i17, CharSequence charSequence, int i18, int i19) {
        replace(i16, i17, charSequence, i18, i19);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public Editable insert(int i16, CharSequence charSequence, int i17, int i18) {
        super.insert(i16, charSequence, i17, i18);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i16, int i17, CharSequence charSequence) {
        a();
        super.replace(i16, i17, charSequence);
        d();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public Editable append(char c16) {
        super.append(c16);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder insert(int i16, CharSequence charSequence, int i17, int i18) {
        super.insert(i16, charSequence, i17, i18);
        return this;
    }

    public d(Class cls, CharSequence charSequence, int i16, int i17) {
        super(charSequence, i16, i17);
        this.f377747e = new ArrayList();
        h.d(cls, "watcherClass must not be null");
        this.f377746d = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(char c16) {
        super.append(c16);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public Appendable append(char c16) {
        super.append(c16);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i16, int i17, CharSequence charSequence, int i18, int i19) {
        a();
        super.replace(i16, i17, charSequence, i18, i19);
        d();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public Editable append(CharSequence charSequence, int i16, int i17) {
        super.append(charSequence, i16, i17);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(CharSequence charSequence, int i16, int i17) {
        super.append(charSequence, i16, i17);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i16, int i17) {
        super.append(charSequence, i16, i17);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public SpannableStringBuilder append(CharSequence charSequence, Object obj, int i16) {
        super.append(charSequence, obj, i16);
        return this;
    }
}
