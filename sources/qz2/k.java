package qz2;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.label.ui.ContactLabelCreateUI;
import com.tencent.mm.plugin.label.ui.widget.MMLabelPanel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMEditText;
import d05.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import ph5.c0;
import wk5.n0;

/* loaded from: classes.dex */
public final class k extends UIComponent {

    /* renamed from: p */
    public static final List f341203p = c0.i(t.class, q.class, r.class, o.class);

    /* renamed from: d */
    public final ArrayList f341204d;

    /* renamed from: e */
    public final ArrayList f341205e;

    /* renamed from: f */
    public final ArrayList f341206f;

    /* renamed from: g */
    public final HashMap f341207g;

    /* renamed from: h */
    public final ArrayList f341208h;

    /* renamed from: i */
    public di5.a f341209i;

    /* renamed from: m */
    public final oh5.g f341210m;

    /* renamed from: n */
    public String f341211n;

    /* renamed from: o */
    public String f341212o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f341204d = new ArrayList();
        this.f341205e = new ArrayList();
        this.f341206f = new ArrayList();
        this.f341207g = new HashMap();
        this.f341208h = new ArrayList();
        this.f341209i = j.f341202d;
        this.f341210m = oh5.h.a(new d(this));
    }

    public final void B3() {
        String string;
        String string2;
        m2.j(d05.o.TAG, "startCreateNewLabel", null);
        Intent intent = new Intent();
        Object value = ((oh5.n) this.f341210m).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        Editable text = ((MMEditText) value).getText();
        if (text != null && (string = text.toString()) != null && (string2 = n0.q0(string).toString()) != null && (!n0.K(string2))) {
            intent.putExtra("create_label_from_search", string2);
        }
        intent.putExtra("Contact_ReportSessionId", this.f341212o);
        intent.putExtra("label_username", this.f341211n);
        String name = ContactLabelCreateUI.class.getName();
        j15.c cVar = new j15.c();
        cVar.d(intent);
        cVar.f276078a.f276079a = getContext();
        cVar.a(name);
        cVar.g(1000);
    }

    public final void C3() {
        for (Class cls : f341203p) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            c cVar = (c) z.f207384a.a(activity).a(cls);
            ArrayList<String> selected = this.f341204d;
            cVar.getClass();
            kotlin.jvm.internal.o.g(selected, "selected");
            Object objB3 = cVar.B3();
            if (objB3 instanceof MMLabelPanel) {
                ((MMLabelPanel) objB3).setTagsSelected(selected);
            }
        }
        this.f341209i.invoke();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j(d05.o.TAG, "onActivityResult: requestCode=" + i16 + ", resultCode=" + i17, null);
        if (i16 == 1000) {
            if (i17 == -1) {
                Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("create_label_by_half_screen_create", -1)) : null;
                if ((numValueOf != null) && (numValueOf == null || numValueOf.intValue() != -1)) {
                    this.f341205e.add(numValueOf);
                    m2.j(d05.o.TAG, "onActivityResult: create new label: " + numValueOf, null);
                }
            }
            Object value = ((oh5.n) this.f341210m).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            Editable text = ((MMEditText) value).getText();
            if (text != null) {
                text.clear();
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f341211n = getIntent().getStringExtra("label_username");
        getIntent().getBooleanExtra("is_stranger", false);
        this.f341212o = getIntent().getStringExtra("Contact_ReportSessionId");
        Object value = ((oh5.n) this.f341210m).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((MMEditText) value).addTextChangedListener(new i(this));
        kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new h(this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new h(this, null), 3, null);
    }
}
