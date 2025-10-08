package xk3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.remittance.bankcard.model.TransferRecordParcel;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitSelectPayeeUI;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class t1 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BankRemitSelectPayeeUI f424524d;

    public t1(BankRemitSelectPayeeUI bankRemitSelectPayeeUI, m1 m1Var) {
        this.f424524d = bankRemitSelectPayeeUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        BankRemitSelectPayeeUI bankRemitSelectPayeeUI = this.f424524d;
        int size = ((ArrayList) bankRemitSelectPayeeUI.f147234i).size();
        if (bankRemitSelectPayeeUI.f147237o > -1) {
            size++;
        }
        return bankRemitSelectPayeeUI.f147238p > -1 ? size + 1 : size;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        int i17;
        BankRemitSelectPayeeUI bankRemitSelectPayeeUI = this.f424524d;
        int i18 = bankRemitSelectPayeeUI.f147237o;
        if (i16 == i18 || i16 == (i17 = bankRemitSelectPayeeUI.f147238p)) {
            return null;
        }
        if (i16 < i17) {
            return ((ArrayList) bankRemitSelectPayeeUI.f147234i).get(i16 - 1);
        }
        if ((i17 > -1) && i16 > i17) {
            return i18 > -1 ? ((ArrayList) bankRemitSelectPayeeUI.f147234i).get(i16 - 2) : ((ArrayList) bankRemitSelectPayeeUI.f147234i).get(i16 - 1);
        }
        if (i18 > -1) {
            return ((ArrayList) bankRemitSelectPayeeUI.f147234i).get(i16 - 1);
        }
        m2.j("MicroMsg.BankRemitSelectPayeeUI", "maybe wrong pos: [%s,%s,%s]", Integer.valueOf(i16), Integer.valueOf(bankRemitSelectPayeeUI.f147237o), Integer.valueOf(bankRemitSelectPayeeUI.f147238p));
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        BankRemitSelectPayeeUI bankRemitSelectPayeeUI = this.f424524d;
        return (i16 == bankRemitSelectPayeeUI.f147237o || i16 == bankRemitSelectPayeeUI.f147238p) ? 0 : 1;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Throwable {
        int itemViewType = getItemViewType(i16);
        BankRemitSelectPayeeUI bankRemitSelectPayeeUI = this.f424524d;
        if (view == null) {
            if (itemViewType == 0) {
                view = LayoutInflater.from(bankRemitSelectPayeeUI.getContext()).inflate(R.layout.f44290jy, viewGroup, false);
            } else {
                view = LayoutInflater.from(bankRemitSelectPayeeUI.getContext()).inflate(R.layout.f44291jz, viewGroup, false);
                s1 s1Var = new s1(bankRemitSelectPayeeUI, null);
                s1Var.f424518a = (CdnImageView) view.findViewById(R.id.az9);
                s1Var.f424519b = (TextView) view.findViewById(R.id.azb);
                s1Var.f424520c = (TextView) view.findViewById(R.id.az_);
                view.setTag(s1Var);
            }
        }
        if (itemViewType == 0) {
            TextView textView = (TextView) view.findViewById(R.id.az8);
            if (bankRemitSelectPayeeUI.f147237o == i16) {
                textView.setText(R.string.aey);
            } else {
                if (bankRemitSelectPayeeUI.f147238p == i16) {
                    textView.setText(R.string.aew);
                } else {
                    textView.setText("");
                    m2.s("MicroMsg.BankRemitSelectPayeeUI", "wrong header pos: %s", Integer.valueOf(i16));
                }
            }
        } else if (itemViewType != 1) {
            m2.s("MicroMsg.BankRemitSelectPayeeUI", "unknown type: %d", Integer.valueOf(itemViewType));
        } else {
            s1 s1Var2 = (s1) view.getTag();
            TransferRecordParcel transferRecordParcel = (TransferRecordParcel) getItem(i16);
            if (transferRecordParcel != null) {
                s1Var2.f424518a.b(transferRecordParcel.f147166f, 0, 0, R.color.a9e);
                boolean zK0 = x8.K0(transferRecordParcel.f147170m);
                BankRemitSelectPayeeUI bankRemitSelectPayeeUI2 = s1Var2.f424521d;
                String str = transferRecordParcel.f147169i;
                if (zK0) {
                    s1Var2.f424519b.setText(str);
                } else {
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    AppCompatActivity context = bankRemitSelectPayeeUI2.getContext();
                    String string = bankRemitSelectPayeeUI2.getContext().getString(R.string.aev, str, transferRecordParcel.f147170m);
                    ((w90.e) xVar).getClass();
                    s1Var2.f424519b.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
                }
                s1Var2.f424520c.setText(bankRemitSelectPayeeUI2.getString(R.string.aev, transferRecordParcel.f147167g, transferRecordParcel.f147165e));
            } else {
                s1Var2.f424518a.setImageResource(R.color.a9e);
                s1Var2.f424519b.setText("");
                s1Var2.f424520c.setText("");
                m2.s("MicroMsg.BankRemitSelectPayeeUI", "empty record", null);
            }
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i16) {
        BankRemitSelectPayeeUI bankRemitSelectPayeeUI = this.f424524d;
        return (i16 == bankRemitSelectPayeeUI.f147237o || i16 == bankRemitSelectPayeeUI.f147238p) ? false : true;
    }
}
