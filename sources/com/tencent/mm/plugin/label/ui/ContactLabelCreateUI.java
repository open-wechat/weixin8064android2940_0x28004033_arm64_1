package com.tencent.mm.plugin.label.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMClearEditText;
import g61.c;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.n8;
import nz2.a;
import oz2.a1;
import oz2.w0;
import oz2.x0;
import oz2.y0;
import oz2.z0;
import tw4.e1;
import wk5.n0;
import wq4.yu3;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/label/ui/ContactLabelCreateUI;", "Lcom/tencent/mm/plugin/label/ui/ContactLabelBaseUI;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ContactLabelCreateUI extends ContactLabelBaseUI implements u0 {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f134736p = 0;

    /* renamed from: f, reason: collision with root package name */
    public MMClearEditText f134737f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f134738g;

    /* renamed from: h, reason: collision with root package name */
    public Button f134739h;

    /* renamed from: i, reason: collision with root package name */
    public String f134740i;

    /* renamed from: m, reason: collision with root package name */
    public String f134741m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f134742n;

    /* renamed from: o, reason: collision with root package name */
    public final int f134743o = 36;

    public final void N6() {
        MMClearEditText mMClearEditText = this.f134737f;
        if (mMClearEditText != null) {
            Editable text = mMClearEditText.getText();
            o.f(text, "getText(...)");
            m2.j("MicroMsg.ContactLabelCreateUI", "updateCanSaveStatus " + n0.q0(text).toString(), null);
            if (!n0.K(r0)) {
                Button button = this.f134739h;
                if (button != null) {
                    button.setEnabled(true);
                    return;
                }
                return;
            }
            Button button2 = this.f134739h;
            if (button2 != null) {
                button2.setEnabled(false);
            }
        }
    }

    @Override // com.tencent.mm.plugin.label.ui.ContactLabelBaseUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e18;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        m2.j("MicroMsg.Label.ContactLabelRecommendUI", "onClickDialogSpaceOnHalfScreenMode", null);
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f134740i = getIntent().getStringExtra("Contact_ReportSessionId");
        this.f134741m = getIntent().getStringExtra("label_username");
        this.f134737f = (MMClearEditText) findViewById(R.id.so5);
        this.f134738g = (TextView) findViewById(R.id.dhl);
        MMClearEditText mMClearEditText = this.f134737f;
        if (mMClearEditText != null) {
            mMClearEditText.setFilters(new x0[]{new x0(this)});
        }
        MMClearEditText mMClearEditText2 = this.f134737f;
        if (mMClearEditText2 != null) {
            mMClearEditText2.addTextChangedListener(new y0(this));
        }
        String stringExtra = getIntent().getStringExtra("create_label_from_search");
        m2.j("MicroMsg.ContactLabelCreateUI", "createLabelFromSearch: " + stringExtra, null);
        MMClearEditText mMClearEditText3 = this.f134737f;
        if (mMClearEditText3 != null) {
            mMClearEditText3.setText(stringExtra);
        }
        Button button = (Button) findViewById(R.id.f40544so4);
        this.f134739h = button;
        if (button != null) {
            button.setEnabled(false);
        }
        Button button2 = this.f134739h;
        if (button2 != null) {
            button2.setOnClickListener(new z0(this));
        }
        N6();
        setMMTitle(R.string.g9h);
        setBackBtn(new a1(this), 0);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        n8.e().s(c.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        n8.e().a(c.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.ContactLabelCreateUI", "onSceneEnd: errType=" + i16 + ", errCode=" + i17 + ", errMsg=" + str, null);
        Integer numValueOf = n1Var != null ? Integer.valueOf(n1Var.getType()) : null;
        if (numValueOf != null && numValueOf.intValue() == 635) {
            if (i16 != 0 || i17 != 0) {
                hideLoading();
                setResult(0);
                e1.s(this, getString(R.string.f45800cv), "", new w0(this));
                return;
            }
            hideLoading();
            if (n1Var instanceof a) {
                LinkedList linkedList = ((a) n1Var).f315584g;
                m2.j("MicroMsg.ContactLabelCreateUI", "createdLabelPairList: " + linkedList.size(), null);
                if (!linkedList.isEmpty()) {
                    int i18 = ((yu3) linkedList.get(0)).f415539e;
                    Intent intent = new Intent();
                    intent.putExtra("create_label_by_half_screen_create", i18);
                    setResult(-1, intent);
                    m2.j("MicroMsg.ContactLabelCreateUI", "save new label success id=" + i18 + ", label=" + ((yu3) linkedList.get(0)).f415538d, null);
                } else {
                    m2.s("MicroMsg.ContactLabelCreateUI", "createdLabelPairList is empty", null);
                }
            } else {
                setResult(0);
            }
            finish();
        }
    }
}
