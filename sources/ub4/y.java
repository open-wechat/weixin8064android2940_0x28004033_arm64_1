package ub4;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public final class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f371994d;

    /* renamed from: e */
    public final /* synthetic */ Context f371995e;

    public y(z zVar, Context context) {
        this.f371994d = zVar;
        this.f371995e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f371994d;
        RecyclerView.LayoutManager layoutManager = zVar.f371998e.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        View viewFindViewByPosition = ((LinearLayoutManager) layoutManager).findViewByPosition(zVar.f372003m);
        MMEditText mMEditText = viewFindViewByPosition != null ? (MMEditText) viewFindViewByPosition.findViewById(R.id.b62) : null;
        if (mMEditText != null) {
            mMEditText.requestFocus();
        }
        if (mMEditText != null) {
            mMEditText.setSelection(mMEditText.getText().length());
        }
        zVar.f372004n++;
        m2.j("MicroMsg.EditorEditCaptionView", "repeat " + zVar.f372004n, null);
        InputMethodManager inputMethodManager = (InputMethodManager) this.f371995e.getSystemService("input_method");
        if (inputMethodManager == null || inputMethodManager.showSoftInput(mMEditText, 0) || zVar.f372004n >= 5) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).E(zVar.f372005o, 50L);
    }
}
