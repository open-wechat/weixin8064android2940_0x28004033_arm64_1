package s25;

import android.content.Context;
import android.widget.TextView;
import bv4.n0;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;
import java.util.List;
import kotlin.jvm.internal.o;
import mx0.a0;
import mx0.b0;
import ox0.i2;

/* loaded from: classes.dex */
public final class a extends r {
    @Override // c75.r
    public int e() {
        return R.layout.e_x;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        j item = (j) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        String str = item.f351530f;
        int iHashCode = str.hashCode();
        Context context = holder.f20431e;
        switch (iHashCode) {
            case -1140598940:
                if (str.equals("fake_user_create_chatroom_choose_open_im")) {
                    String strMa = ((i2) ((b0) n0.c(b0.class))).ma("3552365301", "openim_acct_type_title", a0.TYPE_WORDING);
                    ((TextView) holder.n(R.id.f40569ci2)).setText(context.getString(R.string.f46323sk) + strMa);
                    ((MMTextView) holder.n(R.id.spf)).setVisibility(item.f351536o ? 0 : 8);
                    break;
                }
                break;
            case -181849474:
                if (str.equals("fake_user_create_chatroom_select_contact_in_chatroom")) {
                    ((TextView) holder.n(R.id.f40569ci2)).setText(context.getString(R.string.o2p));
                    ((MMTextView) holder.n(R.id.spf)).setVisibility(item.f351536o ? 0 : 8);
                    break;
                }
                break;
            case 434583587:
                if (str.equals("fake_user_create_chatroom_select_chatroom")) {
                    ((TextView) holder.n(R.id.f40569ci2)).setText(context.getString(R.string.o2o));
                    ((TextView) holder.n(R.id.n0e)).setVisibility(0);
                    break;
                }
                break;
            case 1914591481:
                if (str.equals("fake_user_create_chatroom_face_2_face")) {
                    ((TextView) holder.n(R.id.f40569ci2)).setText(context.getString(R.string.o2n));
                    ((MMTextView) holder.n(R.id.spf)).setVisibility(item.f351536o ? 0 : 8);
                    break;
                }
                break;
        }
        super.h(holder, item, i16, i17, z16, list);
    }
}
