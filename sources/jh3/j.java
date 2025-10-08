package jh3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recharge.ui.form.MallFormView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import rg0.j1;

/* loaded from: classes13.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public List f280049a;

    /* renamed from: c, reason: collision with root package name */
    public final MallFormView f280051c;

    /* renamed from: d, reason: collision with root package name */
    public y f280052d;

    /* renamed from: b, reason: collision with root package name */
    public ih3.a f280050b = null;

    /* renamed from: e, reason: collision with root package name */
    public boolean f280053e = false;

    public j(MallFormView mallFormView) {
        this.f280051c = null;
        this.f280051c = mallFormView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [hh3.e] */
    /* JADX WARN: Type inference failed for: r4v6, types: [hh3.e] */
    public void a(boolean z16) throws JSONException {
        List list;
        ?? Fa = hh3.e.da().fa();
        if (Fa == 0 || Fa.isEmpty()) {
            Fa = new ArrayList();
            ih3.a aVarGa = hh3.e.ga();
            if (aVarGa != null) {
                Fa.add(aVarGa);
                hh3.e.da().aa(aVarGa);
            }
        } else {
            String str = (String) j1.u().d().l(6, null);
            for (int i16 = 0; i16 < Fa.size(); i16++) {
                ih3.a aVar = (ih3.a) Fa.get(i16);
                boolean zK0 = x8.K0(aVar.f270049a);
                String str2 = aVar.f270049a;
                if (!zK0 && str2.equals(str)) {
                    boolean zK02 = x8.K0(aVar.f270050b);
                    MallFormView mallFormView = this.f280051c;
                    if (zK02 || !aVar.f270050b.equals(mallFormView.getContext().getString(R.string.kxw))) {
                        aVar.f270050b = mallFormView.getContext().getString(R.string.kxw);
                        hh3.e.da().ma(Fa);
                    }
                } else if (!x8.K0(str2) && x8.K0(aVar.f270050b) && (list = this.f280049a) != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String[] strArr = (String[]) it.next();
                        if (str2.equals(ih3.b.a(strArr[2]))) {
                            String str3 = strArr[1];
                            aVar.f270050b = str3;
                            m2.j("MicroMsg.CommonHintViewConfig", "add name: %s", str3);
                            break;
                        }
                    }
                    hh3.e.da().ma(Fa);
                }
            }
        }
        y yVar = this.f280052d;
        synchronized (yVar) {
            yVar.f280067f = Fa;
            yVar.notifyDataSetChanged();
        }
        if (Fa.size() <= 0 || !z16) {
            return;
        }
        ih3.a aVar2 = (ih3.a) Fa.get(0);
        this.f280050b = aVar2;
        b(aVar2);
    }

    public void b(ih3.a aVar) {
        this.f280050b = aVar;
        MallFormView mallFormView = this.f280051c;
        if (aVar == null) {
            mallFormView.getContentEditText().setText("");
            mallFormView.getTipsTv().setText("");
            return;
        }
        boolean zK0 = x8.K0(mallFormView.getText());
        String str = aVar.f270049a;
        if (zK0 || !mallFormView.getText().equals(str)) {
            mallFormView.getContentEditText().setText(ih3.b.b(str));
        }
        mallFormView.getContentEditText().setSelection(mallFormView.getContentEditText().getText().length());
        Context context = mallFormView.getContext();
        ih3.a aVar2 = this.f280050b;
        int i16 = aVar2.f270052d;
        if (i16 == 3) {
            mallFormView.getTipsTv().setText(this.f280050b.f270050b);
            mallFormView.getTipsTv().setTextColor(context.getResources().getColor(R.color.a2e));
            return;
        }
        if (i16 == 1) {
            if (x8.K0(aVar2.f270050b)) {
                String string = context.getString(R.string.kxx);
                if (!x8.K0(this.f280050b.f270051c)) {
                    string = string + context.getString(R.string.kxp, this.f280050b.f270051c);
                }
                mallFormView.getTipsTv().setText(string);
                mallFormView.getTipsTv().setTextColor(context.getResources().getColor(R.color.a28));
                return;
            }
            ih3.a aVar3 = this.f280050b;
            String str2 = aVar3.f270050b;
            if (!x8.K0(aVar3.f270051c)) {
                str2 = str2 + context.getString(R.string.kxp, this.f280050b.f270051c);
            }
            mallFormView.getTipsTv().setText(str2);
            mallFormView.getTipsTv().setTextColor(context.getResources().getColor(R.color.a0c));
            return;
        }
        if (i16 == 2) {
            if (x8.K0(aVar2.f270051c)) {
                mallFormView.getTipsTv().setText("");
                mallFormView.getTipsTv().setTextColor(context.getResources().getColor(R.color.a28));
                return;
            } else {
                mallFormView.getTipsTv().setText(this.f280050b.f270051c);
                mallFormView.getTipsTv().setTextColor(context.getResources().getColor(R.color.a0c));
                return;
            }
        }
        if (i16 == 0) {
            if (x8.K0(aVar2.f270051c)) {
                if (x8.K0(this.f280050b.f270050b)) {
                    mallFormView.getTipsTv().setText("");
                    mallFormView.getTipsTv().setTextColor(context.getResources().getColor(R.color.a0c));
                    return;
                } else {
                    mallFormView.getTipsTv().setText(this.f280050b.f270050b);
                    mallFormView.getTipsTv().setTextColor(context.getResources().getColor(R.color.a28));
                    return;
                }
            }
            if (x8.K0(this.f280050b.f270050b)) {
                mallFormView.getTipsTv().setText(this.f280050b.f270051c);
                mallFormView.getTipsTv().setTextColor(context.getResources().getColor(R.color.a0c));
                return;
            }
            mallFormView.getTipsTv().setText(this.f280050b.f270050b + context.getString(R.string.kxp, this.f280050b.f270051c));
            mallFormView.getTipsTv().setTextColor(context.getResources().getColor(R.color.a28));
        }
    }
}
