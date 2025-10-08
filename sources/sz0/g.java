package sz0;

import com.tencent.mm.R;
import com.tencent.mm.plugin.account.friend.ui.FindMContactAddUI;

/* loaded from: classes13.dex */
public class g implements rz0.k0 {

    /* renamed from: a */
    public final /* synthetic */ FindMContactAddUI f359733a;

    public g(FindMContactAddUI findMContactAddUI) {
        this.f359733a = findMContactAddUI;
    }

    @Override // rz0.k0
    public void notifyDataSetChanged() {
        FindMContactAddUI findMContactAddUI = this.f359733a;
        int i16 = findMContactAddUI.f68896u;
        if (i16 != 2 && i16 == 1) {
            findMContactAddUI.f68892q.setText(findMContactAddUI.getString(R.string.cg9));
        } else {
            findMContactAddUI.f68892q.setText(findMContactAddUI.getString(R.string.cg8, Integer.valueOf(findMContactAddUI.f68885g.getCount())));
        }
        if (findMContactAddUI.f68885g.d()) {
            if (findMContactAddUI.f68896u != 1 && findMContactAddUI.f68892q.getVisibility() == 0 && findMContactAddUI.f68891p != null) {
                findMContactAddUI.f68892q.setVisibility(8);
                findMContactAddUI.f68891p.setVisibility(0);
            }
        } else if (findMContactAddUI.f68896u != 1 && findMContactAddUI.f68892q.getVisibility() == 8 && findMContactAddUI.f68891p != null) {
            findMContactAddUI.f68892q.setVisibility(0);
            findMContactAddUI.f68891p.setVisibility(8);
        }
        if (findMContactAddUI.f68885g.c() <= 0 || findMContactAddUI.f68896u == 1) {
            findMContactAddUI.f68888m.setText(findMContactAddUI.getResources().getQuantityString(R.plurals.i, findMContactAddUI.f68885g.getCount(), Integer.valueOf(findMContactAddUI.f68885g.getCount())));
        } else {
            findMContactAddUI.f68888m.setText(findMContactAddUI.getResources().getQuantityString(R.plurals.f, findMContactAddUI.f68885g.c(), Integer.valueOf(findMContactAddUI.f68885g.c())));
        }
    }
}
