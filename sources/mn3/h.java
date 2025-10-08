package mn3;

import android.content.res.Resources;
import android.database.Cursor;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.history.ui.ScannerHistoryUI;
import com.tencent.mm.plugin.scanner.l1;
import com.tencent.mm.plugin.scanner.model.p0;
import com.tencent.mm.ui.r9;
import go3.e3;
import qp4.m1;
import rg0.j1;
import rj.k;

/* loaded from: classes10.dex */
public class h extends r9 {

    /* renamed from: o */
    public final /* synthetic */ ScannerHistoryUI f306009o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ScannerHistoryUI scannerHistoryUI) {
        super(scannerHistoryUI, new ln3.a());
        this.f306009o = scannerHistoryUI;
        r(true);
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        ln3.a aVar = (ln3.a) obj;
        if (aVar == null) {
            aVar = new ln3.a();
        }
        aVar.convertFrom(cursor);
        return aVar;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        i iVar;
        String str;
        ln3.a aVar = (ln3.a) getItem(i16);
        ScannerHistoryUI scannerHistoryUI = this.f306009o;
        if (view == null) {
            view = View.inflate(scannerHistoryUI.getContext(), R.layout.chr, null);
            iVar = new i(scannerHistoryUI, null);
            iVar.f306010a = (ImageView) view.findViewById(R.id.hhr);
            iVar.f306011b = (TextView) view.findViewById(R.id.hjn);
            iVar.f306012c = (TextView) view.findViewById(R.id.hjl);
            iVar.f306013d = (TextView) view.findViewById(R.id.hhg);
            view.setTag(iVar);
        } else {
            iVar = (i) view.getTag();
        }
        e3 e3VarB = p0.b(aVar.field_xmlContent, aVar.field_funcType);
        iVar.f306011b.setText(e3VarB.field_title);
        iVar.f306012c.setText(m1.f(scannerHistoryUI, aVar.field_ScanTime, true));
        iVar.f306013d.setText(e3VarB.field_subtitle);
        int dimensionPixelSize = scannerHistoryUI.getResources().getDimensionPixelSize(R.dimen.a9d);
        iVar.f306010a.setImageResource(R.drawable.ccy);
        if (TextUtils.isEmpty(e3VarB.field_thumburl)) {
            iVar.f306010a.setImageResource(R.drawable.ccy);
        } else {
            wu0.f fVar = new wu0.f();
            fVar.f417286g = vj0.b.D();
            l1 l1VarDa = l1.da();
            String str2 = e3VarB.field_thumburl;
            l1VarDa.getClass();
            if (j1.a()) {
                str = String.format("%s/scanbook_%s", l1VarDa.f149422d + "image/scan/img", k.g(str2.getBytes()));
            } else {
                str = "";
            }
            fVar.f417285f = str;
            fVar.f417281b = true;
            fVar.f417299t = false;
            fVar.f417280a = true;
            fVar.f417290k = dimensionPixelSize;
            fVar.f417289j = dimensionPixelSize;
            fVar.f417294o = R.drawable.ccy;
            vu0.a.b().h(e3VarB.field_thumburl, iVar.f306010a, fVar.a());
        }
        return view;
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        c();
        q();
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        s(l1.da().fa().getAll());
        notifyDataSetChanged();
    }
}
