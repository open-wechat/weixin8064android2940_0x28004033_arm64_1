package ix2;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public class y implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274974d;

    public y(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274974d = groupSolitatireEditUI;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        System.currentTimeMillis();
        int i16 = GroupSolitatireEditUI.V;
        GroupSolitatireEditUI groupSolitatireEditUI = this.f274974d;
        groupSolitatireEditUI.U6();
        if (groupSolitatireEditUI.f133767w instanceof MMEditText) {
            String string = editable.toString();
            try {
                string = ((nt1.b) ((qt1.r) bv4.n0.c(qt1.r.class))).aa(string);
            } catch (Exception e16) {
                m2.e("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "afterTextChanged() emojiSoftBank2Unicode %s %s", e16.getClass().getSimpleName(), e16.getMessage());
            }
            int iIntValue = ((Integer) ((MMEditText) groupSolitatireEditUI.f133767w).getTag(R.id.guj)).intValue();
            int iY = gx2.g.y(string);
            if (iIntValue == 1) {
                if (iY > gx2.g.u() * 2) {
                    int iL = gx2.g.l(string, gx2.g.u() * 2);
                    editable.delete(iL, editable.length());
                    string = string.substring(0, iL);
                }
                hx2.a aVar = groupSolitatireEditUI.C;
                aVar.H = string;
                aVar.L = 1;
            } else if (iIntValue == 2) {
                groupSolitatireEditUI.C.I = string;
            } else if (iIntValue == 3) {
                hx2.b bVar = (hx2.b) ((MMEditText) groupSolitatireEditUI.f133767w).getTag(R.id.guh);
                if (bVar != null) {
                    if (iY > gx2.g.v() * 2) {
                        int iL2 = gx2.g.l(string, gx2.g.v() * 2);
                        editable.delete(iL2, editable.length());
                        string = string.substring(0, iL2);
                    }
                    bVar.f265588e = string;
                }
            } else if (iIntValue == 4) {
                if (iY > gx2.g.t() * 2) {
                    int iL3 = gx2.g.l(string, gx2.g.t() * 2);
                    editable.delete(iL3, editable.length());
                    string = string.substring(0, iL3);
                }
                groupSolitatireEditUI.C.f265583J = string;
            }
        }
        groupSolitatireEditUI.X6(false);
        groupSolitatireEditUI.f133767w.postDelayed(new n(this), 100L);
        System.currentTimeMillis();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
