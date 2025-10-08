package com.tencent.mapsdk.internal;

import android.graphics.Color;
import android.graphics.Rect;
import com.tencent.mapsdk.internal.ao;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorBuilding;
import com.tencent.tencentmap.mapsdk.maps.model.IndoorInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes11.dex */
public abstract class po<D extends ao> extends au<D> implements ev {
    protected IndoorInfo b_;

    /* renamed from: d */
    private boolean f32105d;

    /* renamed from: n */
    public final az f32115n;

    /* renamed from: o */
    volatile boolean f32116o;

    /* renamed from: p */
    private Object f32117p;

    /* renamed from: q */
    private boolean f32118q;

    /* renamed from: r */
    private Selectable.OnSelectedListener f32119r;

    /* renamed from: s */
    private float f32120s;

    /* renamed from: t */
    private boolean f32121t;

    /* renamed from: u */
    private boolean f32122u;

    /* renamed from: b */
    private boolean f32104b = false;

    /* renamed from: e */
    protected float f32106e = 1.0f;

    /* renamed from: f */
    protected int f32107f = Color.argb(17, 0, 163, 255);

    /* renamed from: g */
    protected int f32108g = Color.argb(255, 0, 163, 255);

    /* renamed from: h */
    protected float f32109h = 0.0f;

    /* renamed from: i */
    protected boolean f32110i = true;

    /* renamed from: j */
    protected boolean f32111j = false;

    /* renamed from: k */
    protected AtomicInteger f32112k = new AtomicInteger(0);

    /* renamed from: l */
    protected int f32113l = 2;

    /* renamed from: m */
    public int f32114m = -1;

    /* renamed from: v */
    private final long f32123v = System.nanoTime();

    public po(az azVar) {
        this.f32115n = azVar;
    }

    private az d() {
        return this.f32115n;
    }

    private void e() {
        this.f32116o = true;
    }

    private Selectable.OnSelectedListener f() {
        return this.f32119r;
    }

    private static void g() {
    }

    private static void h() {
    }

    public int a() {
        return this.f32114m;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable
    /* renamed from: b */
    public Rect getBound(ey eyVar) {
        return new Rect();
    }

    public int getFillColor() {
        return this.f32107f;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Boundable
    public List<Boundable<ey>> getGroupBounds() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this);
        return arrayList;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.model.IOverlay
    public String getId() {
        return this.c_;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable
    public int getLevel() {
        return this.f32113l;
    }

    public float getRotation() {
        return this.f32120s;
    }

    public int getStrokeColor() {
        return this.f32108g;
    }

    public float getStrokeWidth() {
        return this.f32106e;
    }

    public Object getTag() {
        return this.f32117p;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable
    public int getZIndex() {
        return (int) this.f32109h;
    }

    public void h_() {
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Tappable
    public boolean handleOnTap() {
        return false;
    }

    public boolean isClickable() {
        return this.f32105d;
    }

    public boolean isDraggable() {
        return this.f32121t;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Removable
    public boolean isRemoved() {
        return this.f32122u;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable
    public boolean isSelected() {
        return this.f32118q;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Visible
    public boolean isVisible() {
        return this.b_ != null ? this.f32110i && this.f32104b : this.f32110i;
    }

    public void j_() {
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.mapsdk.internal.ez
    public final long o() {
        return this.f32123v;
    }

    public void p() {
    }

    @Override // com.tencent.mapsdk.internal.ev
    public boolean q() {
        return false;
    }

    @Override // com.tencent.mapsdk.internal.ev
    public final void r() {
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Removable
    public void releaseData() {
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Removable
    public final void remove() {
        this.f32119r = null;
        this.f32115n.d(getId());
        h_();
        this.f32122u = true;
    }

    @Override // com.tencent.mapsdk.internal.ex
    public final IndoorInfo s() {
        return this.b_;
    }

    public void setClickable(boolean z16) {
        this.f32105d = z16;
    }

    public void setDraggable(boolean z16) {
        this.f32121t = z16;
    }

    public void setFillColor(int i16) {
        this.f32107f = i16;
        w();
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable, com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay
    public void setLevel(int i16) {
        this.f32113l = i16;
        w();
    }

    public void setRotation(float f16) {
        this.f32120s = f16;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable
    public void setSelected(boolean z16) {
        this.f32118q = z16;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Selectable
    public void setSelectedListener(Selectable.OnSelectedListener onSelectedListener) {
        this.f32119r = onSelectedListener;
    }

    public void setStrokeColor(int i16) {
        this.f32108g = i16;
        w();
    }

    public void setStrokeWidth(float f16) {
        this.f32106e = f16;
        w();
    }

    public void setTag(Object obj) {
        this.f32117p = obj;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Visible
    public void setVisible(boolean z16) {
        this.f32110i = z16;
        w();
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable
    public void setZIndex(int i16) {
        setZIndex(i16);
    }

    @Override // com.tencent.mapsdk.internal.ex
    public final boolean t() {
        return this.f32104b;
    }

    @Override // com.tencent.mapsdk.internal.ex
    public void u() {
        if (this.b_ != null) {
            this.f32104b = false;
            setVisible(false);
        }
        p();
    }

    public final boolean v() {
        if (this.f32112k.get() > 0) {
            this.f32111j = true;
            this.f32112k.set(0);
        }
        return this.f32111j;
    }

    public void w() {
        if (this.f32116o) {
            return;
        }
        this.f32112k.incrementAndGet();
        this.f32111j = true;
    }

    public final void x() {
        this.f32116o = false;
        w();
    }

    public final String y() {
        return this.c_;
    }

    private void a(int i16) {
        this.f32114m = i16;
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable
    public void setZIndex(float f16) {
        this.f32109h = f16;
        w();
    }

    @Override // com.tencent.mapsdk.internal.ex
    public final void a(IndoorInfo indoorInfo) {
        this.b_ = indoorInfo;
    }

    @Override // com.tencent.mapsdk.internal.ex
    public void a(IndoorBuilding indoorBuilding) {
        IndoorInfo indoorInfo = this.b_;
        if (indoorInfo != null) {
            boolean zEquals = indoorInfo.toString().equals(indoorBuilding.toString());
            this.f32104b = zEquals;
            setVisible(zEquals);
        }
        p();
    }

    @Override // com.tencent.mapsdk.internal.au, com.tencent.mapsdk.internal.et
    public final void a(GL10 gl10) {
        az azVar;
        boolean zV = v();
        j_();
        if (zV && (azVar = this.f32115n) != null) {
            azVar.H();
        }
        this.f32111j = false;
    }
}
