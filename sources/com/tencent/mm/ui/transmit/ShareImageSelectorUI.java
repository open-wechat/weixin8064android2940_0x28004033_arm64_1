package com.tencent.mm.ui.transmit;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import b45.b7;
import b45.c7;
import b45.d7;
import b45.e7;
import b45.f7;
import b45.g7;
import b45.h7;
import b45.j7;
import bv4.n0;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.x1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.chatting.ChattingUI;
import com.tencent.mm.ui.contact.SelectContactUI;
import com.tencent.mm.ui.contact.h5;
import dl.d4;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import oq4.l;
import r20.e;
import s20.f;
import tw4.e1;

/* loaded from: classes9.dex */
public class ShareImageSelectorUI extends MMActivity implements AdapterView.OnItemClickListener {

    /* renamed from: n */
    public static int f197674n = 1;

    /* renamed from: e */
    public String f197675e;

    /* renamed from: f */
    public View f197676f;

    /* renamed from: g */
    public ImageView f197677g;

    /* renamed from: h */
    public ListView f197678h;

    /* renamed from: i */
    public final View.OnClickListener f197679i = new b7(this);

    /* renamed from: m */
    public final q3 f197680m = new c7(this);

    public final void K6() {
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        x1.g(doFavoriteEvent, 6, this.f197675e);
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212565i = this;
        d4Var.f212569m = 52;
        doFavoriteEvent.e();
        g0.INSTANCE.c(11048, 3, 0, 0);
        q3 q3Var = this.f197680m;
        if (q3Var != null) {
            q3Var.sendEmptyMessageDelayed(0, 800L);
        }
    }

    public final void L6() throws ClassNotFoundException {
        Intent intent = new Intent(this, (Class<?>) SelectContactUI.class);
        h5.e();
        intent.putExtra("list_attr", h5.f193834j);
        intent.putExtra("titile", getString(R.string.fu));
        intent.putExtra("list_type", 11);
        intent.putExtra("shareImage", true);
        intent.putExtra("shareImagePath", this.f197675e);
        startActivityForResult(intent, 1001);
    }

    public final void M6() {
        Intent intent = new Intent();
        intent.putExtra("Ksnsupload_type", 0);
        intent.putExtra("sns_kemdia_path", this.f197675e);
        intent.putExtra("need_result", true);
        l.n(getContext(), "sns", ".ui.SnsUploadUI", intent, 1002);
    }

    public final void N6() {
        e1.G(getContext(), getString(R.string.bm8), getString(R.string.bm_), true, new e7(this), new f7(this));
    }

    public final void O6() {
        e1.f(getContext(), getString(R.string.gus), new String[]{getString(R.string.bmb), getString(R.string.bmc), getString(R.string.bma)}, null, "", true, new g7(this), new h7(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cn3;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1001) {
            if (i16 != 1002) {
                m2.s("MicroMsg.ShareImageSelectorUI", "unknow result", null);
                return;
            } else if (i17 != -1) {
                m2.s("MicroMsg.ShareImageSelectorUI", "user cancle", null);
                return;
            } else {
                a.makeText(getContext(), R.string.bb2, 0).show();
                finish();
                return;
            }
        }
        if (i17 != -1) {
            m2.s("MicroMsg.ShareImageSelectorUI", "user cancle", null);
            return;
        }
        ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("Select_Contact") : null;
        if (stringArrayListExtra != null && stringArrayListExtra.size() == 1) {
            Intent intent2 = new Intent(this, (Class<?>) ChattingUI.class);
            intent2.putExtra("Chat_User", stringArrayListExtra.get(0));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/ui/transmit/ShareImageSelectorUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/ui/transmit/ShareImageSelectorUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        N6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int iIntValue;
        super.onCreate(bundle);
        Object objL = n8.b().q().l(229635, null);
        if ((objL instanceof Integer) && ((iIntValue = ((Integer) objL).intValue()) == 0 || iIntValue == 1)) {
            f197674n = iIntValue;
        }
        setMMTitle(R.string.gus);
        setBackBtn(new d7(this));
        getIntent().getIntExtra("Select_Conv_Type", 2);
        this.f197675e = getIntent().getStringExtra("intent_extra_image_path");
        this.f197676f = findViewById(R.id.j8c);
        ImageView imageView = (ImageView) findViewById(R.id.h88);
        this.f197677g = imageView;
        imageView.setOnClickListener(this.f197679i);
        this.f197678h = (ListView) findViewById(R.id.i38);
        this.f197678h.setAdapter((ListAdapter) new j7(this));
        this.f197678h.setOnItemClickListener(this);
        if (f197674n == 1) {
            setTitleVisibility(8);
            this.f197678h.setVisibility(8);
            this.f197677g.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            this.f197677g.setPadding(0, 0, 0, 0);
            this.f197677g.setOnClickListener(null);
            this.f197676f.setBackgroundColor(getResources().getColor(R.color.j_));
            O6();
        }
        System.currentTimeMillis();
        Bitmap bitmapS0 = x.s0(((e) ((f) n0.c(f.class))).da(this.f197675e), com.tencent.mm.sdk.platformtools.l.a(this.f197675e));
        if (bitmapS0 != null && !bitmapS0.isRecycled()) {
            this.f197677g.setImageBitmap(bitmapS0);
        }
        System.currentTimeMillis();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/transmit/ShareImageSelectorUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        if (i16 == 0) {
            L6();
        } else if (i16 == 1) {
            M6();
        } else if (i16 != 2) {
            m2.e("MicroMsg.ShareImageSelectorUI", "unknow postion.", null);
        } else {
            K6();
        }
        ie0.a.h(this, "com/tencent/mm/ui/transmit/ShareImageSelectorUI", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (f197674n == 1) {
            O6();
        }
    }
}
