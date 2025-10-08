package tb4;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;
import com.tencent.mm.plugin.vlog.ui.LabelSlider;
import java.util.List;

/* loaded from: classes7.dex */
public final class a4 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final EditorPanelHolder f363026f;

    /* renamed from: g, reason: collision with root package name */
    public final String f363027g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f363028h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f363029i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f363030m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f363031n;

    /* renamed from: o, reason: collision with root package name */
    public final List f363032o;

    /* renamed from: p, reason: collision with root package name */
    public final String[] f363033p;

    /* renamed from: q, reason: collision with root package name */
    public float f363034q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f363035r;

    /* renamed from: s, reason: collision with root package name */
    public int f363036s;

    /* renamed from: t, reason: collision with root package name */
    public final di5.l f363037t;

    /* renamed from: u, reason: collision with root package name */
    public final di5.l f363038u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(EditorPanelHolder holder, ui3.z status) throws Resources.NotFoundException {
        super(status, null);
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363026f = holder;
        this.f363027g = "MicroMsg.TrackDurationScalePlugin";
        this.f363028h = oh5.h.a(new u3(this));
        this.f363029i = oh5.h.a(new z3(this));
        this.f363030m = oh5.h.a(new r3(this));
        this.f363031n = oh5.h.a(new s3(this));
        this.f363032o = ph5.c0.i(Float.valueOf(0.5f), Float.valueOf(0.75f), Float.valueOf(1.0f), Float.valueOf(1.5f), Float.valueOf(2.0f));
        String[] stringArray = holder.getContext().getResources().getStringArray(R.array.f34877ah);
        kotlin.jvm.internal.o.f(stringArray, "getStringArray(...)");
        this.f363033p = stringArray;
        this.f363034q = 1.0f;
        this.f363037t = new t3(status);
        this.f363038u = new v3(status);
        holder.setOnVisibleChangeCallback(new q3(this));
        holder.setCloseTouchOutside(false);
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        EditorPanelHolder editorPanelHolder = this.f363026f;
        if (!editorPanelHolder.h()) {
            return false;
        }
        editorPanelHolder.setShow(false);
        return true;
    }

    public final void z(float f16) {
        this.f363034q = f16;
        Float fValueOf = Float.valueOf(f16);
        List list = this.f363032o;
        int iIndexOf = list.indexOf(fValueOf);
        if (iIndexOf < 0) {
            iIndexOf = list.size() / 2;
        }
        this.f363036s = iIndexOf;
        oh5.g gVar = this.f363029i;
        ((LabelSlider) ((oh5.n) gVar).getValue()).setLabelCount(list.size());
        ((LabelSlider) ((oh5.n) gVar).getValue()).setSelection(iIndexOf);
        ((LabelSlider) ((oh5.n) gVar).getValue()).setLabels(ph5.z.u0(this.f363033p));
        ((LabelSlider) ((oh5.n) gVar).getValue()).setCallback(new w3(this));
        ((View) ((oh5.n) this.f363030m).getValue()).setOnClickListener(new x3(this));
        ((View) ((oh5.n) this.f363031n).getValue()).setOnClickListener(new y3(this));
        this.f363035r = false;
        this.f363026f.setShow(true);
    }
}
