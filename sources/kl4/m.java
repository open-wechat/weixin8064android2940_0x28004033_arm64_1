package kl4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.newtips.model.q;
import com.tencent.mm.plugin.welab.ui.WelabMainUI;
import java.util.HashMap;
import wq4.f96;

/* loaded from: classes9.dex */
public class m implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f291337d;

    /* renamed from: e, reason: collision with root package name */
    public final jl4.a f291338e;

    /* renamed from: f, reason: collision with root package name */
    public final View f291339f;

    public m(ImageView imageView, TextView textView, jl4.a aVar, View view) {
        this.f291337d = textView;
        this.f291338e = aVar;
        this.f291339f = view;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        jl4.a aVar = this.f291338e;
        if (aVar == null) {
            return null;
        }
        return (String) ((HashMap) WelabMainUI.f177904r).get(aVar.field_LabsAppId);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f291339f;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, q qVar) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        TextView textView = this.f291337d;
        if (z16) {
            textView.setVisibility(0);
            return true;
        }
        textView.setVisibility(8);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(q qVar, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }
}
