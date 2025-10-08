package pl3;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes6.dex */
public final class g2 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final k f328204d;

    /* renamed from: e, reason: collision with root package name */
    public final j f328205e;

    /* renamed from: f, reason: collision with root package name */
    public final l f328206f;

    /* renamed from: g, reason: collision with root package name */
    public final m f328207g;

    /* renamed from: h, reason: collision with root package name */
    public final n f328208h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f328209i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f328204d = new k();
        this.f328205e = new j();
        this.f328206f = new l();
        this.f328207g = new m();
        this.f328208h = new n();
        this.f328209i = oh5.h.a(new f2(this));
    }

    public final hl.w1 I3() {
        return (hl.w1) ((oh5.n) this.f328209i).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.ear;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("\u6d6e\u7a97\u8c03\u8bd5\u9875\u9762");
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 != null) {
            baseMvvmActivityC32.setBackBtn(new x1(this));
        }
        hl.w1 w1VarI3 = I3();
        if (w1VarI3.f263033f == null) {
            w1VarI3.f263033f = (Button) w1VarI3.f263028a.findViewById(R.id.rgx);
        }
        w1VarI3.f263033f.setOnClickListener(new y1(this));
        hl.w1 w1VarI32 = I3();
        if (w1VarI32.f263034g == null) {
            w1VarI32.f263034g = (Button) w1VarI32.f263028a.findViewById(R.id.f39431m73);
        }
        w1VarI32.f263034g.setOnClickListener(new z1(this));
        hl.w1 w1VarI33 = I3();
        if (w1VarI33.f263029b == null) {
            w1VarI33.f263029b = (Button) w1VarI33.f263028a.findViewById(R.id.lps);
        }
        w1VarI33.f263029b.setOnClickListener(new a2(this));
        hl.w1 w1VarI34 = I3();
        if (w1VarI34.f263031d == null) {
            w1VarI34.f263031d = (Button) w1VarI34.f263028a.findViewById(R.id.rma);
        }
        w1VarI34.f263031d.setOnClickListener(new b2(this));
        hl.w1 w1VarI35 = I3();
        if (w1VarI35.f263030c == null) {
            w1VarI35.f263030c = (Button) w1VarI35.f263028a.findViewById(R.id.rcd);
        }
        w1VarI35.f263030c.setOnClickListener(new c2(this));
        hl.w1 w1VarI36 = I3();
        if (w1VarI36.f263035h == null) {
            w1VarI36.f263035h = (Button) w1VarI36.f263028a.findViewById(R.id.sla);
        }
        w1VarI36.f263035h.setOnClickListener(new d2(this));
        hl.w1 w1VarI37 = I3();
        if (w1VarI37.f263032e == null) {
            w1VarI37.f263032e = (Button) w1VarI37.f263028a.findViewById(R.id.slc);
        }
        w1VarI37.f263032e.setOnClickListener(new e2(this));
        k kVar = this.f328204d;
        kVar.x(7, "wx26377be1b78047fa#0#1");
        kVar.a2("http://wx.qlogo.cn/mmhead/Q3auHgzwzM7cib02bUAQiaOxzSFVxZXDQiccCjibshBnZsic3MdbxMv1qew/96");
        kVar.b2("\u8dd1\u6b65\u8bb0\u5f55\u4eea");
        kVar.d2(1);
        j jVar = this.f328205e;
        jVar.x(33, "wx26377be1b78047fa#0#2");
        jVar.a2("http://wx.qlogo.cn/mmhead/Q3auHgzwzM7cib02bUAQiaOxzSFVxZXDQiccCjibshBnZsic3MdbxMv1qew/96");
        jVar.b2("\u8dd1\u6b65\u8bb0\u5f55\u4eea");
        jVar.d2(4096);
        l lVar = this.f328206f;
        lVar.x(17, "wx26377be1b78047fa#0#3");
        lVar.a2("http://wx.qlogo.cn/mmhead/Q3auHgzwzM7cib02bUAQiaOxzSFVxZXDQiccCjibshBnZsic3MdbxMv1qew/96");
        lVar.b2("\u5c0f\u7a0b\u5e8fVoip");
        lVar.d2(32);
        m mVar = this.f328207g;
        mVar.x(16, "wx26377be1b78047fa#0#4");
        mVar.a2("http://wx.qlogo.cn/mmhead/Q3auHgzwzM7cib02bUAQiaOxzSFVxZXDQiccCjibshBnZsic3MdbxMv1qew/96");
        mVar.b2("\u738b\u8005\u8363\u8000");
        mVar.d2(16);
        n nVar = this.f328208h;
        nVar.x(6, "wx26377be1b78047fa#0#5");
        nVar.a2("http://wx.qlogo.cn/mmhead/Q3auHgzwzM7cib02bUAQiaOxzSFVxZXDQiccCjibshBnZsic3MdbxMv1qew/96");
        nVar.b2("\u97f3\u4e50\u6d4b\u8bd5\u6700\u5927\u5b57\u7b26\u6570\u91cf");
        nVar.d2(2);
    }
}
