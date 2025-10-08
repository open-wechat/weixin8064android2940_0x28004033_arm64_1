package com.tencent.mm.pluginsdk.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/FileSelectorPreviewUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "com/tencent/mm/pluginsdk/ui/v0", "app_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes3.dex */
public final class FileSelectorPreviewUI extends MMSecDataActivity {

    /* renamed from: n */
    public static final /* synthetic */ int f179468n = 0;

    /* renamed from: e */
    public WxRecyclerView f179469e;

    /* renamed from: f */
    public TextView f179470f;

    /* renamed from: g */
    public WeButton f179471g;

    /* renamed from: h */
    public ArrayList f179472h = new ArrayList();

    /* renamed from: i */
    public final Intent f179473i = new Intent();

    /* renamed from: m */
    public String f179474m = "";

    public final void L6() {
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jq4.o oVar = (jq4.o) d05.z.f207384a.a(context).a(jq4.o.class);
        int size = this.f179472h.size();
        if (size <= 0) {
            TextView textView = oVar.f282340d;
            if (textView == null) {
                return;
            }
            textView.setVisibility(4);
            return;
        }
        TextView textView2 = oVar.f282340d;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = oVar.f282340d;
        if (textView3 == null) {
            return;
        }
        textView3.setText(oVar.getContext().getString(R.string.dcy, Integer.valueOf(size)));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        nt0.k2.d().c("KEY_DARA_CENTER_FILE_SELECTOR_SELECTED_FILE_LIST", true).i("INTENT_KEY_DATA_LIST", this.f179472h);
        Intent intent = this.f179473i;
        intent.putExtra("RESULT_KEY_LAST_SELECTED_TAB", getIntent().getIntExtra("INTENT_KEY_LAST_SELECTED_TAB", 0));
        setResult(-1, intent);
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dm;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return ph5.q1.h(setImportUIComponents, jq4.o.class);
        }
        return null;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        androidx.recyclerview.widget.c2 adapter;
        qo4.l1.f(this);
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        Object objB = nt0.k2.d().c("KEY_DARA_CENTER_FILE_SELECTOR_SELECTED_FILE_LIST", true).b("INTENT_KEY_DATA_LIST");
        ArrayList arrayList = objB instanceof ArrayList ? (ArrayList) objB : null;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        this.f179472h = arrayList;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.lqa);
        this.f179469e = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.pluginsdk.ui.FileSelectorPreviewUI$buildItemConverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new u0(new w0(this.this$0));
            }
        }, this.f179472h, false);
        WxRecyclerView wxRecyclerView2 = this.f179469e;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setAdapter(wxRecyclerAdapter);
        }
        if (getIntent().getBooleanExtra("INTENT_KEY_SCROLL_TO_LAST", false)) {
            WxRecyclerView wxRecyclerView3 = this.f179469e;
            int itemCount = (wxRecyclerView3 == null || (adapter = wxRecyclerView3.getAdapter()) == null) ? 0 : adapter.getItemCount();
            WxRecyclerView wxRecyclerView4 = this.f179469e;
            if (wxRecyclerView4 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(itemCount - 1));
                Collections.reverse(arrayList2);
                ie0.a.d(wxRecyclerView4, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/FileSelectorPreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "scrollToPosition", "(I)V");
                wxRecyclerView4.Z0(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(wxRecyclerView4, "com/tencent/mm/pluginsdk/ui/FileSelectorPreviewUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
        this.f179470f = (TextView) findViewById(R.id.qxd);
        WeButton weButton = (WeButton) findViewById(R.id.hr2);
        this.f179471g = weButton;
        if (weButton != null) {
            weButton.setOnClickListener(new x0(this));
        }
        TextView textView = this.f179470f;
        if (textView != null) {
            textView.setVisibility(x8.L0(this.f179472h) ? 0 : 8);
        }
        WxRecyclerView wxRecyclerView5 = this.f179469e;
        if (wxRecyclerView5 != null) {
            wxRecyclerView5.setVisibility(x8.L0(this.f179472h) ? 8 : 0);
        }
        WeButton weButton2 = this.f179471g;
        if (weButton2 == null) {
            return;
        }
        weButton2.setEnabled(!x8.L0(this.f179472h));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        WeButton weButton;
        super.onResume();
        L6();
        if (x8.K0(this.f179474m)) {
            String stringExtra = getIntent().getStringExtra("INTENT_KEY_ACTION_BUTTON_TEXT");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.f179474m = stringExtra;
        }
        if (x8.K0(this.f179474m) || (weButton = this.f179471g) == null) {
            return;
        }
        weButton.setText(this.f179474m);
    }
}
