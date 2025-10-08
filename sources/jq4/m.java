package jq4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.FileSelectorPreviewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.button.WeButton;
import d05.j0;
import java.util.ArrayList;
import nt0.i2;
import nt0.k2;

/* loaded from: classes7.dex */
public final class m extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public TextView f282332d;

    /* renamed from: e, reason: collision with root package name */
    public WeButton f282333e;

    /* renamed from: f, reason: collision with root package name */
    public View f282334f;

    /* renamed from: g, reason: collision with root package name */
    public int f282335g;

    /* renamed from: h, reason: collision with root package name */
    public int f282336h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f282337i;

    /* renamed from: m, reason: collision with root package name */
    public i f282338m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f282335g = 1;
        this.f282337i = new ArrayList();
    }

    public final void B3(boolean z16) {
        i2 i2VarC = k2.d().c("KEY_DARA_CENTER_FILE_SELECTOR_SELECTED_FILE_LIST", true);
        ArrayList arrayList = this.f282337i;
        i2VarC.i("INTENT_KEY_DATA_LIST", arrayList);
        m2.j("MicroMsg.FileSelectorBottomBarUIC", "startSelectedFileListHalfScreen() called previewDataList:" + arrayList.size(), null);
        Intent intent = new Intent(getContext(), (Class<?>) FileSelectorPreviewUI.class);
        j0.a(intent, o.class);
        intent.putExtra("INTENT_KEY_LAST_SELECTED_TAB", this.f282335g);
        WeButton weButton = this.f282333e;
        CharSequence text = weButton != null ? weButton.getText() : null;
        if (text == null) {
            text = "";
        }
        intent.putExtra("INTENT_KEY_ACTION_BUTTON_TEXT", text);
        intent.putExtra("INTENT_KEY_SCROLL_TO_LAST", z16);
        j15.c cVar = new j15.c();
        cVar.d(intent);
        cVar.f276078a.f276079a = getContext();
        cVar.b(MMHalfScreenDialogFragment.class);
        cVar.e(true);
        cVar.a("com.tencent.mm.pluginsdk.ui.FileSelectorPreviewUI");
        cVar.g(8);
    }

    public final void C3() {
        int i16;
        TextView textView = this.f282332d;
        if (textView == null) {
            return;
        }
        if (this.f282336h > 0) {
            if (textView != null) {
                textView.setText(getContext().getString(R.string.dcy, Integer.valueOf(this.f282336h)));
            }
            i16 = 0;
        } else {
            i16 = 4;
        }
        textView.setVisibility(i16);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        TextView textView = (TextView) getActivity().findViewById(R.id.qxn);
        if (textView != null) {
            oj.p0(textView.getPaint());
            textView.setOnClickListener(new j(this));
        } else {
            textView = null;
        }
        this.f282332d = textView;
        C3();
        WeButton weButton = (WeButton) getActivity().findViewById(R.id.hrg);
        this.f282333e = weButton;
        if (weButton != null) {
            weButton.setEnabled(this.f282336h > 0);
        }
        WeButton weButton2 = this.f282333e;
        if (weButton2 != null) {
            weButton2.setOnClickListener(new k(this));
        }
        View viewFindViewById = getActivity().findViewById(R.id.lrc);
        this.f282334f = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new l(this));
        }
    }
}
