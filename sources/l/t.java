package l;

import java.nio.channels.Selector;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes11.dex */
public final class t {

    /* renamed from: a */
    public final w f294795a;

    /* renamed from: b */
    public int f294796b = -1;

    /* renamed from: c */
    public s f294797c;

    /* renamed from: d */
    public kb5.d f294798d;

    /* renamed from: e */
    public d f294799e;

    /* renamed from: f */
    public CountDownLatch f294800f;

    /* renamed from: g */
    public Selector f294801g;

    /* renamed from: h */
    public Set f294802h;

    /* renamed from: i */
    public List f294803i;

    public t(w wVar) {
        if (wVar == null) {
            throw new IllegalArgumentException("lookupParams".concat(" can not be null"));
        }
        this.f294795a = wVar;
    }

    public t a(int i16) {
        if (c.a.s(i16)) {
            throw new IllegalArgumentException("curNetStack".concat(" is invalid"));
        }
        this.f294796b = i16;
        return this;
    }

    public t b(kb5.d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("statMerge".concat(" can not be null"));
        }
        this.f294798d = dVar;
        return this;
    }

    public t c(s sVar) {
        if (sVar == null) {
            throw new IllegalArgumentException("sorter".concat(" can not be null"));
        }
        this.f294797c = sVar;
        return this;
    }

    public t d(w wVar) {
        t tVar = new t(wVar);
        tVar.a(this.f294796b);
        tVar.c(this.f294797c);
        tVar.b(this.f294798d);
        d dVar = this.f294799e;
        if (dVar == null) {
            throw new IllegalArgumentException("transaction".concat(" can not be null"));
        }
        tVar.f294799e = dVar;
        CountDownLatch countDownLatch = this.f294800f;
        if (countDownLatch == null) {
            throw new IllegalArgumentException("countDownLatch".concat(" can not be null"));
        }
        tVar.f294800f = countDownLatch;
        tVar.f294801g = this.f294801g;
        Set set = this.f294802h;
        if (set == null) {
            throw new IllegalArgumentException("dnses".concat(" can not be null"));
        }
        tVar.f294802h = set;
        List list = this.f294803i;
        if (list == null) {
            throw new IllegalArgumentException("sessions".concat(" can not be null"));
        }
        tVar.f294803i = list;
        return tVar;
    }

    public int e() {
        if (c.a.s(this.f294796b)) {
            throw new IllegalStateException("mCurNetStack".concat(" is not initialized yet"));
        }
        return this.f294796b;
    }

    public Set f() {
        Set set = this.f294802h;
        if (set != null) {
            return set;
        }
        throw new IllegalStateException("mDnses".concat(" is not initialized yet"));
    }

    public List g() {
        List list = this.f294803i;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("mSessions".concat(" is not initialized yet"));
    }

    public s h() {
        s sVar = this.f294797c;
        if (sVar != null) {
            return sVar;
        }
        throw new IllegalStateException("mSorter".concat(" is not initialized yet"));
    }

    public kb5.d i() {
        kb5.d dVar = this.f294798d;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalStateException("mStatMerge".concat(" is not initialized yet"));
    }

    public d j() {
        d dVar = this.f294799e;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalStateException("mTransaction".concat(" is not initialized yet"));
    }

    public String toString() {
        return "LookupContext{mLookupParams=" + this.f294795a + ", mCurNetStack=" + this.f294796b + ", mSorter=" + this.f294797c + ", mStatMerge=" + this.f294798d + ", mTransaction=" + this.f294799e + ", mCountDownLatch=" + this.f294800f + ", mSelector=" + this.f294801g + ", mDnses=" + this.f294802h + ", mSessions=" + this.f294803i + '}';
    }
}
