package w24;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.pluginsdk.model.app.z;
import com.tencent.mm.sdk.platformtools.m2;
import ds.i0;
import ht4.o0;
import ht4.u0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public class e extends BaseAdapter implements o0 {

    /* renamed from: d */
    public final Context f388645d;

    /* renamed from: e */
    public boolean f388646e = false;

    /* renamed from: f */
    public final int f388647f;

    /* renamed from: g */
    public List f388648g;

    public e(Context context, int i16) {
        this.f388647f = 0;
        this.f388645d = context;
        this.f388647f = i16;
        a();
    }

    public final void a() {
        this.f388648g = new ArrayList();
        z zVarGa = l5.ga();
        zVarGa.getClass();
        Cursor cursorRawQuery = zVarGa.rawQuery("select * from AppInfo where status = " + this.f388647f + " and (appType is null or appType not like ',1,')", new String[0]);
        if (cursorRawQuery == null) {
            m2.e("MicroMsg.AppInfoStorage", "getAppByStatusExcludeByType: curosr is null", null);
            cursorRawQuery = null;
        }
        if (cursorRawQuery != null) {
            int count = cursorRawQuery.getCount();
            for (int i16 = 0; i16 < count; i16++) {
                cursorRawQuery.moveToPosition(i16);
                com.tencent.mm.pluginsdk.model.app.m mVar = new com.tencent.mm.pluginsdk.model.app.m();
                mVar.convertFrom(cursorRawQuery);
                i0 i0Var = (i0) n0.c(i0.class);
                String str = mVar.field_appId;
                ((cs.c) i0Var).getClass();
                if (w.q(this.f388645d, str)) {
                    this.f388648g.add(mVar);
                }
            }
            cursorRawQuery.close();
        }
    }

    public boolean c(int i16) {
        int size = ((ArrayList) this.f388648g).size();
        return i16 >= size && i16 < size + ((4 - (((ArrayList) this.f388648g).size() % 4)) % 4);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f388648g).size() + ((4 - (((ArrayList) this.f388648g).size() % 4)) % 4);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        if (c(i16)) {
            return null;
        }
        return ((ArrayList) this.f388648g).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        s sVar;
        View viewInflate;
        Context context = this.f388645d;
        if (view == null) {
            sVar = new s();
            viewInflate = View.inflate(context, R.layout.hx, null);
            sVar.f388666a = (ImageView) viewInflate.findViewById(R.id.a3c);
            sVar.f388667b = (TextView) viewInflate.findViewById(R.id.a3b);
            sVar.f388668c = (TextView) viewInflate.findViewById(R.id.a3d);
            sVar.f388669d = viewInflate.findViewById(R.id.a3e);
            viewInflate.setTag(sVar);
        } else {
            sVar = (s) view.getTag();
            viewInflate = view;
        }
        View view2 = sVar.f388669d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/openapi/AppAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/subapp/ui/openapi/AppAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (c(i16)) {
            sVar.f388666a.setVisibility(4);
            sVar.f388667b.setVisibility(4);
            sVar.f388668c.setVisibility(4);
            return viewInflate;
        }
        com.tencent.mm.pluginsdk.model.app.m mVar = (com.tencent.mm.pluginsdk.model.app.m) getItem(i16);
        sVar.f388666a.setVisibility(0);
        Bitmap bitmapGa = ((cs.c) ((i0) n0.c(i0.class))).ga(mVar.field_appId, 1, is4.a.g(context));
        if (bitmapGa == null) {
            sVar.f388666a.setBackgroundResource(R.drawable.bg4);
        } else {
            sVar.f388666a.setBackgroundDrawable(new BitmapDrawable(bitmapGa));
        }
        sVar.f388668c.setVisibility(0);
        sVar.f388668c.setText(((cs.c) ((i0) n0.c(i0.class))).ya(context, mVar));
        if (this.f388646e) {
            sVar.f388667b.setVisibility(0);
        } else {
            sVar.f388667b.setVisibility(8);
        }
        return viewInflate;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        a();
        notifyDataSetChanged();
    }
}
