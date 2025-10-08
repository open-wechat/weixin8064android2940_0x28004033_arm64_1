package com.tencent.mm.view;

import ah0.v;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.rfx.RfxPagView;
import com.tencent.mm.rfx.h;
import com.tencent.mm.rfx.i;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.libpag.PAGComposition;
import org.libpag.PAGFile;
import org.libpag.PAGLayer;
import org.libpag.PAGTextLayer;
import org.libpag.PAGView;
import s65.a2;
import s65.b2;
import s65.c2;
import s65.d2;
import s65.e2;
import s65.f2;
import s65.u1;
import s65.v1;
import s65.w1;
import s65.x1;
import s65.y1;
import s65.z1;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001:\u00041234B\u001b\b\u0016\u0012\u0006\u0010*\u001a\u00020)\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u00a2\u0006\u0004\b-\u0010.B#\b\u0016\u0012\u0006\u0010*\u001a\u00020)\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u0012\u0006\u0010/\u001a\u00020\u0002\u00a2\u0006\u0004\b-\u00100J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0011\u001a\u0004\u0018\u00010\rR*\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@BX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010 \u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u001b8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0013\u0010(\u001a\u0004\u0018\u00010%8F\u00a2\u0006\u0006\u001a\u0004\b&\u0010'\u00a8\u00065"}, d2 = {"Lcom/tencent/mm/view/MMPAGView;", "Landroid/widget/FrameLayout;", "", "mode", "Loh5/f0;", "setScaleMode", "count", "setRepeatCount", "", ConstantsKinda.INTENT_LITEAPP_PATH, "setComposition", "Lorg/libpag/PAGFile;", "pagFile", "Lcom/tencent/mm/rfx/RfxPagFile;", "rfxPagFile", "Lorg/libpag/PAGComposition;", "getComposition", "getRfxComposition", "", "value", "g", "Z", "getUseRfx", "()Z", "setUseRfx", "(Z)V", "useRfx", "", "getProgress", "()D", "setProgress", "(D)V", "progress", "getPath", "()Ljava/lang/String;", "setPath", "(Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "bitmap", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "s65/u1", "s65/v1", "s65/w1", "s65/x1", "libmmui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public class MMPAGView extends FrameLayout {

    /* renamed from: d */
    public final String f200011d;

    /* renamed from: e */
    public final PAGView f200012e;

    /* renamed from: f */
    public final RfxPagView f200013f;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean useRfx;

    /* renamed from: h */
    public final ConcurrentHashMap f200015h;

    /* renamed from: i */
    public final ConcurrentHashMap f200016i;

    /* renamed from: m */
    public final ConcurrentHashMap f200017m;

    /* renamed from: n */
    public final ConcurrentHashMap f200018n;

    /* renamed from: o */
    public final w1 f200019o;

    /* renamed from: p */
    public final x1 f200020p;

    /* renamed from: q */
    public boolean f200021q;

    /* renamed from: r */
    public int f200022r;

    /* renamed from: s */
    public double f200023s;

    /* renamed from: t */
    public boolean f200024t;

    /* renamed from: u */
    public int f200025u;

    /* renamed from: v */
    public double f200026v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMPAGView(Context context) {
        super(context);
        o.g(context, "context");
        this.f200011d = "MMPAGView@" + hashCode();
        this.f200012e = new PAGView(getContext());
        this.f200013f = new RfxPagView(getContext());
        this.f200015h = new ConcurrentHashMap();
        this.f200016i = new ConcurrentHashMap();
        this.f200017m = new ConcurrentHashMap();
        this.f200018n = new ConcurrentHashMap();
        this.f200019o = new w1();
        this.f200020p = new x1();
        e();
    }

    private final void setUseRfx(boolean z16) {
        this.useRfx = z16;
        v.V(new f2(this, z16));
    }

    public final void a(v1 v1Var) {
        Object objPutIfAbsent;
        Object objPutIfAbsent2;
        m2.j(this.f200011d, "addListener useRfx:" + this.useRfx + ", listener:" + v1Var, null);
        if (v1Var == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f200015h;
        Object y1Var = concurrentHashMap.get(v1Var);
        if (y1Var == null && (objPutIfAbsent2 = concurrentHashMap.putIfAbsent(v1Var, (y1Var = new y1(v1Var, this)))) != null) {
            y1Var = objPutIfAbsent2;
        }
        this.f200012e.addListener((PAGView.PAGViewListener) y1Var);
        ConcurrentHashMap concurrentHashMap2 = this.f200016i;
        Object z1Var = concurrentHashMap2.get(v1Var);
        if (z1Var == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(v1Var, (z1Var = new z1(v1Var, this)))) != null) {
            z1Var = objPutIfAbsent;
        }
        this.f200013f.addListener((i) z1Var);
    }

    public final void b(u1 u1Var) {
        Object objPutIfAbsent;
        Object objPutIfAbsent2;
        m2.j(this.f200011d, "addPAGFlushListener useRfx:" + this.useRfx + ", listener:" + u1Var, null);
        if (u1Var == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f200017m;
        Object a2Var = concurrentHashMap.get(u1Var);
        if (a2Var == null && (objPutIfAbsent2 = concurrentHashMap.putIfAbsent(u1Var, (a2Var = new a2(u1Var)))) != null) {
            a2Var = objPutIfAbsent2;
        }
        this.f200012e.addPAGFlushListener((PAGView.PAGFlushListener) a2Var);
        ConcurrentHashMap concurrentHashMap2 = this.f200018n;
        Object b2Var = concurrentHashMap2.get(u1Var);
        if (b2Var == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(u1Var, (b2Var = new b2(u1Var)))) != null) {
            b2Var = objPutIfAbsent;
        }
        this.f200013f.addPagFlushListener((h) b2Var);
    }

    public final long c() {
        m2.j(this.f200011d, "get duration useRfx:" + this.useRfx, null);
        return this.useRfx ? this.f200013f.duration() : this.f200012e.duration();
    }

    public final void d() {
        m2.j(this.f200011d, "flush useRfx:" + this.useRfx, null);
        this.f200013f.flush();
        this.f200012e.flush();
    }

    public final void e() {
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        PAGView pAGView = this.f200012e;
        addView(pAGView, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        RfxPagView rfxPagView = this.f200013f;
        addView(rfxPagView, layoutParams2);
        pAGView.setVisibility(this.useRfx ? 8 : 0);
        rfxPagView.setVisibility(this.useRfx ? 0 : 8);
        pAGView.setFrameUpdateListener(new c2(this));
        pAGView.addListener(new d2(this));
        rfxPagView.addListener(new e2(this));
        m2.j(this.f200011d, "init useRfx:" + this.useRfx, null);
    }

    public final boolean f() {
        return this.useRfx ? this.f200013f.isPlaying() : this.f200012e.isPlaying();
    }

    public void g() {
        m2.j(this.f200011d, "play, useRfx:" + this.useRfx, null);
        if (this.useRfx) {
            this.f200013f.play();
        } else {
            this.f200012e.play();
        }
    }

    public final Bitmap getBitmap() {
        m2.j(this.f200011d, "get bitmap useRfx:" + this.useRfx, null);
        return this.useRfx ? this.f200013f.getBitmap() : this.f200012e.getBitmap();
    }

    public PAGComposition getComposition() {
        m2.j(this.f200011d, "getComposition useRfx:" + this.useRfx, null);
        return this.f200012e.getComposition();
    }

    public final String getPath() {
        m2.j(this.f200011d, "get path useRfx:" + this.useRfx, null);
        return this.useRfx ? this.f200013f.getPath() : this.f200012e.getPath();
    }

    public final double getProgress() {
        m2.j(this.f200011d, "get progress useRfx:" + this.useRfx, null);
        return this.useRfx ? this.f200013f.getProgress() : this.f200012e.getProgress();
    }

    public final RfxPagFile getRfxComposition() {
        m2.j(this.f200011d, "getRfxComposition useRfx:" + this.useRfx, null);
        return this.f200013f.getComposition();
    }

    public final boolean getUseRfx() {
        return this.useRfx;
    }

    public final void h() {
        m2.j(this.f200011d, "release useRfx:" + this.useRfx, null);
        this.f200012e.release();
        this.f200013f.release();
    }

    public final void i(v1 v1Var) {
        m2.j(this.f200011d, "removeListener useRfx:" + this.useRfx + ", listener:" + v1Var, null);
        if (v1Var == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f200015h;
        this.f200012e.removeListener((PAGView.PAGViewListener) concurrentHashMap.get(v1Var));
        ConcurrentHashMap concurrentHashMap2 = this.f200016i;
        this.f200013f.removeListener((i) concurrentHashMap2.get(v1Var));
        concurrentHashMap.remove(v1Var);
        concurrentHashMap2.remove(v1Var);
    }

    public final void j(u1 u1Var) {
        m2.j(this.f200011d, "removePAGFlushListener useRfx:" + this.useRfx + ", listener:" + u1Var, null);
        if (u1Var == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f200017m;
        this.f200012e.removePAGFlushListener((PAGView.PAGFlushListener) concurrentHashMap.get(u1Var));
        ConcurrentHashMap concurrentHashMap2 = this.f200018n;
        this.f200013f.removePagFlushListener((h) concurrentHashMap2.get(u1Var));
        concurrentHashMap.remove(u1Var);
        concurrentHashMap2.remove(u1Var);
    }

    public void k(AssetManager assetManager, String path) {
        o.g(assetManager, "assetManager");
        o.g(path, "path");
        m2.j(this.f200011d, "setComposition asset useRfx:" + this.useRfx + ", path:" + path, null);
        if (this.useRfx) {
            this.f200013f.setComposition(RfxPagFile.Load(assetManager, path));
        } else {
            this.f200012e.setComposition(PAGFile.Load(assetManager, path));
        }
    }

    public final void l(String layerName, String customText) {
        o.g(layerName, "layerName");
        o.g(customText, "customText");
        m2.j(this.f200011d, "setCustomText useRfx:" + this.useRfx + ", layerName:" + layerName + ", customText:" + customText, null);
        if (this.useRfx) {
            RfxPagFile composition = this.f200013f.getComposition();
            if (composition != null) {
                composition.setTextforAllTextLayersWithName(layerName, customText);
                return;
            }
            return;
        }
        PAGComposition composition2 = this.f200012e.getComposition();
        PAGLayer[] layersByName = composition2 != null ? composition2.getLayersByName(layerName) : null;
        if (layersByName != null) {
            for (PAGLayer pAGLayer : layersByName) {
                if (pAGLayer.layerType() == 3 && (pAGLayer instanceof PAGTextLayer)) {
                    ((PAGTextLayer) pAGLayer).setText(customText);
                }
            }
        }
    }

    public final boolean m(String value) {
        o.g(value, "value");
        m2.j(this.f200011d, "set path useRfx:" + this.useRfx + ", value:" + value, null);
        return this.useRfx ? this.f200013f.setPath(value) : this.f200012e.setPath(value);
    }

    public final void n() {
        m2.j(this.f200011d, "stop useRfx:" + this.useRfx, null);
        this.f200013f.stop();
        this.f200012e.stop();
    }

    public final void o(boolean z16) {
        String str = this.f200011d;
        m2.j(str, "switch, useRfx:" + z16, null);
        int i16 = r4.H(a3.e()).getInt("FINDER_LIVE_SWTICH_PAG_MODE", 0);
        if (i16 != 0) {
            setUseRfx(i16 != 1);
            m2.j(str, hashCode() + " ignore switch setting, mode:" + i16 + ", useRfx:" + this.useRfx, null);
            return;
        }
        boolean z17 = qy1.d.g().i("clicfg_mmpagview_rfx_switch", 0, false, false) == 1;
        if (z17) {
            m2.j(str, "switch final:" + z16, null);
            setUseRfx(z16);
            return;
        }
        m2.j(str, hashCode() + " ignore switch setting, exptOn:" + z17 + ", useRfx:" + this.useRfx, null);
    }

    public void setComposition(String str) {
        m2.j(this.f200011d, "setComposition useRfx:" + this.useRfx + ", path:" + str, null);
        if (str == null) {
            return;
        }
        if (this.useRfx) {
            this.f200013f.setComposition(RfxPagFile.Load(str));
        } else {
            this.f200012e.setComposition(PAGFile.Load(str));
        }
    }

    public final void setPath(String str) {
        m2.j(this.f200011d, "set path useRfx:" + this.useRfx + ", value:" + str, null);
        if (this.useRfx) {
            this.f200013f.setPath(str);
        } else {
            this.f200012e.setPath(str);
        }
    }

    public final void setProgress(double d16) {
        m2.j(this.f200011d, "set progress useRfx:" + this.useRfx + ", value:" + d16, null);
        this.f200012e.setProgress(d16);
        this.f200013f.setProgress(d16);
    }

    public final void setRepeatCount(int i16) {
        m2.j(this.f200011d, "setRepeatCount useRfx:" + this.useRfx + ", count:" + i16, null);
        this.f200012e.setRepeatCount(i16);
        this.f200013f.setRepeatCount(i16);
    }

    public final void setScaleMode(int i16) {
        m2.j(this.f200011d, "setScaleMode useRfx:" + this.useRfx + ", mode:" + i16, null);
        this.f200012e.setScaleMode(i16);
        this.f200013f.setScaleMode(i16);
    }

    public void setComposition(PAGFile pAGFile) {
        StringBuilder sb6 = new StringBuilder("setComposition pagFile match?");
        sb6.append(!this.useRfx);
        sb6.append(", useRfx:");
        sb6.append(this.useRfx);
        sb6.append(", path:");
        sb6.append(pAGFile != null ? pAGFile.path() : null);
        sb6.append(", pagFile:");
        sb6.append(pAGFile);
        m2.j(this.f200011d, sb6.toString(), null);
        if (this.useRfx) {
            setComposition(pAGFile != null ? pAGFile.path() : null);
        } else {
            this.f200012e.setComposition(pAGFile);
        }
    }

    public void setComposition(RfxPagFile rfxPagFile) {
        StringBuilder sb6 = new StringBuilder("setComposition rfxPagFile match?");
        sb6.append(this.useRfx);
        sb6.append(" useRfx:");
        sb6.append(this.useRfx);
        sb6.append(", path:");
        sb6.append(rfxPagFile != null ? rfxPagFile.path() : null);
        sb6.append(" rfxPagFile:");
        sb6.append(rfxPagFile);
        m2.j(this.f200011d, sb6.toString(), null);
        if (this.useRfx) {
            this.f200013f.setComposition(rfxPagFile);
        } else {
            setComposition(rfxPagFile != null ? rfxPagFile.path() : null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMPAGView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f200011d = "MMPAGView@" + hashCode();
        this.f200012e = new PAGView(getContext());
        this.f200013f = new RfxPagView(getContext());
        this.f200015h = new ConcurrentHashMap();
        this.f200016i = new ConcurrentHashMap();
        this.f200017m = new ConcurrentHashMap();
        this.f200018n = new ConcurrentHashMap();
        this.f200019o = new w1();
        this.f200020p = new x1();
        e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMPAGView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f200011d = "MMPAGView@" + hashCode();
        this.f200012e = new PAGView(getContext());
        this.f200013f = new RfxPagView(getContext());
        this.f200015h = new ConcurrentHashMap();
        this.f200016i = new ConcurrentHashMap();
        this.f200017m = new ConcurrentHashMap();
        this.f200018n = new ConcurrentHashMap();
        this.f200019o = new w1();
        this.f200020p = new x1();
        e();
    }
}
