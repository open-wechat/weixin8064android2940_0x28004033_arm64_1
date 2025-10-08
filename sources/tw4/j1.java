package tw4;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.ui.base.MMAutoSwitchEditText;
import com.tencent.mm.ui.base.MMAutoSwitchEditTextView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class j1 implements TextWatcher, View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public l1 f367688d;

    /* renamed from: e, reason: collision with root package name */
    public k1 f367689e;

    /* renamed from: f, reason: collision with root package name */
    public m1 f367690f;

    /* renamed from: g, reason: collision with root package name */
    public final EditText f367691g;

    /* renamed from: h, reason: collision with root package name */
    public int f367692h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f367693i = 4;

    /* renamed from: m, reason: collision with root package name */
    public String f367694m;

    public j1(EditText editText) {
        this.f367691g = editText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        l1 l1Var;
        ArrayList arrayList;
        MMAutoSwitchEditText mMAutoSwitchEditText;
        this.f367694m = editable.toString();
        m1 m1Var = this.f367690f;
        String str = "";
        if (m1Var != null) {
            Iterator it = ((q1) m1Var).f367760a.f185719i.iterator();
            String str2 = "";
            while (it.hasNext()) {
                MMAutoSwitchEditText mMAutoSwitchEditText2 = (MMAutoSwitchEditText) it.next();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(mMAutoSwitchEditText2.getText().toString().trim())) {
                    str2 = str2 + mMAutoSwitchEditText2.getText().toString().trim();
                }
            }
        }
        int i16 = 0;
        String str3 = "";
        for (int i17 = 0; i17 < this.f367694m.length() && (i16 = i16 + 1) <= this.f367693i; i17++) {
            str3 = str3 + this.f367694m.charAt(i17);
        }
        if (i16 > this.f367693i) {
            EditText editText = this.f367691g;
            editText.setText(str3);
            editText.setSelection(str3.length());
        }
        if (i16 < this.f367693i || (l1Var = this.f367688d) == null) {
            return;
        }
        int i18 = this.f367692h;
        MMAutoSwitchEditTextView mMAutoSwitchEditTextView = ((q1) l1Var).f367760a;
        Iterator it5 = mMAutoSwitchEditTextView.f185719i.iterator();
        while (it5.hasNext()) {
            MMAutoSwitchEditText mMAutoSwitchEditText3 = (MMAutoSwitchEditText) it5.next();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(mMAutoSwitchEditText3.getText().toString().trim())) {
                str = str + mMAutoSwitchEditText3.getText().toString().trim();
            }
        }
        if ((com.tencent.mm.sdk.platformtools.x8.K0(str) || str.length() != mMAutoSwitchEditTextView.f185714d * mMAutoSwitchEditTextView.f185715e) && (arrayList = mMAutoSwitchEditTextView.f185719i) != null && i18 < arrayList.size() - 1 && (mMAutoSwitchEditText = (MMAutoSwitchEditText) arrayList.get(i18 + 1)) != null) {
            mMAutoSwitchEditText.requestFocus();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        k1 k1Var;
        MMAutoSwitchEditText mMAutoSwitchEditText;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMAutoSwitchEditText$AutoSwitchEditTextWatcher", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        if (i16 == 67 && this.f367691g.getText().toString().trim().length() == 0 && (k1Var = this.f367689e) != null) {
            int i17 = this.f367692h;
            MMAutoSwitchEditTextView mMAutoSwitchEditTextView = ((q1) k1Var).f367760a;
            ArrayList arrayList2 = mMAutoSwitchEditTextView.f185719i;
            if (arrayList2 != null && i17 < arrayList2.size() && i17 != 0 && (mMAutoSwitchEditText = (MMAutoSwitchEditText) mMAutoSwitchEditTextView.f185719i.get(i17 - 1)) != null) {
                mMAutoSwitchEditText.requestFocus();
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/base/MMAutoSwitchEditText$AutoSwitchEditTextWatcher", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
