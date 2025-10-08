package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class kj extends r05.d {

    /* renamed from: r, reason: collision with root package name */
    public final String f151747r;

    /* renamed from: s, reason: collision with root package name */
    public final String f151748s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f151749t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj(SettingsPersonalInfoPreviewUI settingsPersonalInfoPreviewUI, Context context, String title, String empty, ArrayList data) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(empty, "empty");
        kotlin.jvm.internal.o.g(data, "data");
        this.f151747r = title;
        this.f151748s = empty;
        this.f151749t = data;
    }

    @Override // r05.d
    public View y() {
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.bj6, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // r05.d
    public void z() {
        super.z();
        TextView textView = (TextView) findViewById(R.id.odf);
        if (textView != null) {
            textView.setText(this.f151747r);
        }
        ArrayList arrayList = this.f151749t;
        if (arrayList == null || arrayList.isEmpty()) {
            View viewFindViewById = findViewById(R.id.lqa);
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI$HalfScreenAddressDlg", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI$HalfScreenAddressDlg", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView2 = (TextView) findViewById(R.id.f40818dg2);
            if (textView2 != null) {
                textView2.setText(this.f151748s);
                textView2.setVisibility(0);
            }
        } else {
            WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.lqa);
            if (wxRecyclerView != null) {
                wxRecyclerView.setLayoutManager(new LinearLayoutManager(wxRecyclerView.getContext(), 1, false));
                wxRecyclerView.setAdapter(new ij(new c75.s() { // from class: com.tencent.mm.plugin.setting.ui.setting.SettingsPersonalInfoPreviewUI$HalfScreenAddressDlg$buildItemConverts$1
                    @Override // c75.s
                    public c75.r getItemConvert(int type) {
                        return new hj(this.this$0);
                    }
                }, arrayList));
            }
        }
        View viewFindViewById2 = findViewById(R.id.f40426bz2);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new jj(this));
        }
    }
}
