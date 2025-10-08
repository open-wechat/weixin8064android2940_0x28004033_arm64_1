package com.tencent.mm.ui;

import android.content.Context;
import android.database.Cursor;
import android.os.Looper;
import android.widget.BaseAdapter;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class r9 extends BaseAdapter implements ht4.o0, ht4.x0 {

    /* renamed from: d */
    public final Object f196424d;

    /* renamed from: e */
    public Context f196425e;

    /* renamed from: h */
    public q9 f196428h;

    /* renamed from: f */
    public Cursor f196426f = null;

    /* renamed from: g */
    public Map f196427g = null;

    /* renamed from: m */
    public final com.tencent.mm.sdk.platformtools.q3 f196430m = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: n */
    public final Runnable f196431n = new p9(this);

    /* renamed from: i */
    public int f196429i = -1;

    public r9(Context context, Object obj) {
        this.f196424d = obj;
        this.f196425e = context;
    }

    public void c() {
        Map map = this.f196427g;
        if (map != null) {
            map.clear();
        }
        Cursor cursor = this.f196426f;
        if (cursor != null) {
            cursor.close();
        }
        this.f196429i = -1;
    }

    public abstract Object d(Object obj, Cursor cursor);

    public final void f() {
        q9 q9Var = this.f196428h;
        if (q9Var != null) {
            q9Var.a(this);
        }
        c();
        q();
        q9 q9Var2 = this.f196428h;
        if (q9Var2 != null) {
            q9Var2.b(this);
        }
    }

    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (obj == null || !(obj instanceof String)) {
            return;
        }
        onNotifyChange((String) obj, null);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.f196429i < 0) {
            this.f196429i = j().getCount();
        }
        return this.f196429i + m();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        if (p(i16)) {
            return n();
        }
        Map map = this.f196427g;
        if (map != null) {
            Object obj = ((HashMap) map).get(Integer.valueOf(i16));
            if (obj != null) {
                return obj;
            }
        }
        if (i16 < 0 || !j().moveToPosition(i16)) {
            return null;
        }
        if (this.f196427g == null) {
            return d(this.f196424d, j());
        }
        Object objD = d(null, j());
        ((HashMap) this.f196427g).put(Integer.valueOf(i16), objD);
        return objD;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return 0L;
    }

    public void h(Object obj) {
        notifyDataSetChanged();
    }

    public Cursor j() {
        Cursor cursor = this.f196426f;
        if (cursor == null || cursor.isClosed()) {
            o();
            nh5.a.d(null, this.f196426f);
        }
        return this.f196426f;
    }

    public Object k(int i16, Object obj) {
        if (p(i16)) {
            return n();
        }
        if (i16 < 0 || !j().moveToPosition(i16)) {
            return null;
        }
        return d(obj, j());
    }

    public int l() {
        if (this.f196429i < 0) {
            this.f196429i = j().getCount();
        }
        return this.f196429i;
    }

    public int m() {
        return 0;
    }

    public Object n() {
        return this.f196424d;
    }

    public abstract void o();

    public void onNotifyChange(String str, ht4.u0 u0Var) {
        f();
    }

    public boolean p(int i16) {
        int i17 = this.f196429i;
        return i16 >= i17 && i16 < i17 + m();
    }

    public abstract void q();

    public void r(boolean z16) {
        if (z16) {
            if (this.f196427g == null) {
                this.f196427g = new HashMap();
            }
        } else {
            Map map = this.f196427g;
            if (map != null) {
                map.clear();
                this.f196427g = null;
            }
        }
    }

    public void s(Cursor cursor) {
        this.f196426f = cursor;
        this.f196429i = -1;
    }
}
