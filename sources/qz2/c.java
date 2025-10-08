package qz2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.widget.MMLabelPanel;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class c extends UIComponent {

    /* renamed from: d */
    public String f341190d;

    /* renamed from: e */
    public String f341191e;

    /* renamed from: f */
    public final oh5.g f341192f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f341192f = oh5.h.a(new b(activity));
    }

    public abstract Object B3();

    public final k C3() {
        return (k) ((oh5.n) this.f341192f).getValue();
    }

    public abstract String D3();

    public void E3() {
        Object objB3 = B3();
        if (objB3 instanceof MMLabelPanel) {
            MMLabelPanel mMLabelPanel = (MMLabelPanel) objB3;
            mMLabelPanel.setTagNormalBG(R.drawable.d1v);
            mMLabelPanel.setTagSelectedBG(R.drawable.d1w);
            mMLabelPanel.setTagNormalTextColorRes(R.color.FG_1);
            mMLabelPanel.setCallBack(new a(this));
        }
    }

    public void F3(ArrayList selectedList) {
        kotlin.jvm.internal.o.g(selectedList, "selectedList");
    }

    public abstract void G3(String str, List list);

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f341190d = getIntent().getStringExtra("label_username");
        getIntent().getBooleanExtra("is_stranger", false);
        this.f341191e = getIntent().getStringExtra("Contact_ReportSessionId");
        E3();
    }
}
