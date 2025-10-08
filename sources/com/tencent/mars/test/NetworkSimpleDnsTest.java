package com.tencent.mars.test;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mars.Mars2;
import com.tencent.mars.mmdns.MMDnsLogic;
import com.tencent.mars.mmdns.MMDnsManager;
import com.tencent.mm.R;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.shadow.core.common.HostConstants;
import hi5.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ji5.k;
import ji5.p;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.d0;
import wk5.n0;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b9\u0010:J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u000e8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\"\u0010\u001f\u001a\u00020\u00158\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010)\u001a\u00020\u000e8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b)\u0010\u0010\u001a\u0004\b*\u0010\u0012\"\u0004\b+\u0010\u0014R\"\u0010,\u001a\u00020\u00158\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b,\u0010\u0017\u001a\u0004\b-\u0010\u0019\"\u0004\b.\u0010\u001bR\"\u0010/\u001a\u00020\"8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b/\u0010$\u001a\u0004\b0\u0010&\"\u0004\b1\u0010(R\"\u00103\u001a\u0002028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108\u00a8\u0006;"}, d2 = {"Lcom/tencent/mars/test/NetworkSimpleDnsTest;", "Landroid/app/Activity;", "Landroid/view/View$OnClickListener;", "Loh5/f0;", "onSetDebugIp", "onSingleHostTest", "onMultiHostTest", "onMultiThreadTest", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "view", "onClick", "Landroid/widget/EditText;", "et_debug_ip", "Landroid/widget/EditText;", "getEt_debug_ip", "()Landroid/widget/EditText;", "setEt_debug_ip", "(Landroid/widget/EditText;)V", "Landroid/widget/Button;", "bt_deubg_ip", "Landroid/widget/Button;", "getBt_deubg_ip", "()Landroid/widget/Button;", "setBt_deubg_ip", "(Landroid/widget/Button;)V", "et_single_host", "getEt_single_host", "setEt_single_host", "bt_single_host", "getBt_single_host", "setBt_single_host", "Landroid/widget/TextView;", "tv_single_host_ret", "Landroid/widget/TextView;", "getTv_single_host_ret", "()Landroid/widget/TextView;", "setTv_single_host_ret", "(Landroid/widget/TextView;)V", "et_multi_host", "getEt_multi_host", "setEt_multi_host", "bt_multi_host", "getBt_multi_host", "setBt_multi_host", "tv_multi_host_ret", "getTv_multi_host_ret", "setTv_multi_host_ret", "Lcom/tencent/mars/mmdns/MMDnsManager;", HostConstants.MANAGER_APPID, "Lcom/tencent/mars/mmdns/MMDnsManager;", "getManager", "()Lcom/tencent/mars/mmdns/MMDnsManager;", "setManager", "(Lcom/tencent/mars/mmdns/MMDnsManager;)V", "<init>", "()V", "mmkernel_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class NetworkSimpleDnsTest extends HellActivity implements View.OnClickListener {
    public Button bt_deubg_ip;
    public Button bt_multi_host;
    public Button bt_single_host;
    public EditText et_debug_ip;
    public EditText et_multi_host;
    public EditText et_single_host;
    private MMDnsManager manager = new MMDnsManager(Mars2.getContext());
    public TextView tv_multi_host_ret;
    public TextView tv_single_host_ret;

    private final void onMultiHostTest() {
        List listB0 = n0.b0(getEt_multi_host().getText().toString(), new String[]{";"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(d0.q(listB0, 10));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            arrayList.add(n0.q0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        ArrayList<String> arrayList3 = new ArrayList<>();
        ph5.n0.M0(arrayList2, arrayList3);
        ArrayList<MMDnsLogic.MMDnsRespItem> simpleDnsIP = ((MMDnsManager) Mars2.getContext().getManager(MMDnsManager.class)).getSimpleDnsIP(arrayList3, 100, 0);
        o.f(simpleDnsIP, "getSimpleDnsIP(...)");
        StringBuilder sb6 = new StringBuilder();
        Iterator<MMDnsLogic.MMDnsRespItem> it6 = simpleDnsIP.iterator();
        while (it6.hasNext()) {
            MMDnsLogic.MMDnsRespItem next2 = it6.next();
            o.f(next2, "next(...)");
            MMDnsLogic.MMDnsRespItem mMDnsRespItem = next2;
            sb6.append(mMDnsRespItem.host);
            sb6.append("\n");
            Iterator<String> it7 = mMDnsRespItem.ipList.iterator();
            while (it7.hasNext()) {
                sb6.append(it7.next());
                sb6.append("\n");
            }
        }
        getTv_multi_host_ret().setText(sb6.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onMultiThreadTest() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("game.weixin.qq.com");
        arrayList.add("dlied4v6.myapp.com");
        arrayList.add("res.wx.qq.com");
        arrayList.add("mmgame.qpic.cn");
        arrayList.add("mmgamevideo.qpic.cn");
        arrayList.add("mmgamevideo2.qpic.cn");
        arrayList.add("c6.y.qq.com");
        arrayList.add("isure6.stream.qqmusic.qq.com");
        arrayList.add("music.163.com");
        arrayList.add("prewxacode.wxqcloud.qq.com.cn");
        arrayList.add("launchwxacode.wxqcloud.qq.com.cn");
        arrayList.add("channels.weixin.qq.com");
        arrayList.add("finder.video.qq.com");
        arrayList.add("wxadliteapp.gdt.qq.com");
        arrayList.add("wx.qlogo.cn");
        arrayList.add("mmecoa.qpic.cn");
        arrayList.add("mmbiz.qlogo.cn");
        arrayList.add("mmbiz.qpic.cn");
        arrayList.add("search.weixin.qq.com");
        arrayList.add("wyw-astra-pics-1258344707.cos.accelerate.myqcloud.com");
        arrayList.add("dldir1v6.qq.com");
        arrayList.add("dldir1.qq.com");
        ArrayList arrayList2 = new ArrayList();
        for (int i16 = 1; i16 < 9; i16++) {
            arrayList2.add(arrayList.get(p.i(new k(0, arrayList.size() - 1), e.f262034d)));
        }
        Mars2.getContext().addManager(MMDnsManager.class, new MMDnsManager(Mars2.getContext()));
        ((MMDnsManager) Mars2.getContext().getManager(MMDnsManager.class)).setDebugIp("101.226.96.41", 80);
        o.f(((MMDnsManager) Mars2.getContext().getManager(MMDnsManager.class)).getSimpleDnsIP(arrayList2, 50, 0), "getSimpleDnsIP(...)");
    }

    private final void onSetDebugIp() {
        ((MMDnsManager) Mars2.getContext().getManager(MMDnsManager.class)).setDebugIp(getEt_debug_ip().getText().toString(), 80);
    }

    private final void onSingleHostTest() {
        String string = getEt_single_host().getText().toString();
        ArrayList<String> host = ((MMDnsManager) Mars2.getContext().getManager(MMDnsManager.class)).getHost(string);
        o.f(host, "getHost(...)");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(string);
        sb6.append("\n");
        Iterator<String> it = host.iterator();
        while (it.hasNext()) {
            sb6.append(it.next());
            sb6.append("\n");
        }
        getTv_single_host_ret().setText(sb6.toString());
    }

    public final Button getBt_deubg_ip() {
        Button button = this.bt_deubg_ip;
        if (button != null) {
            return button;
        }
        o.o("bt_deubg_ip");
        throw null;
    }

    public final Button getBt_multi_host() {
        Button button = this.bt_multi_host;
        if (button != null) {
            return button;
        }
        o.o("bt_multi_host");
        throw null;
    }

    public final Button getBt_single_host() {
        Button button = this.bt_single_host;
        if (button != null) {
            return button;
        }
        o.o("bt_single_host");
        throw null;
    }

    public final EditText getEt_debug_ip() {
        EditText editText = this.et_debug_ip;
        if (editText != null) {
            return editText;
        }
        o.o("et_debug_ip");
        throw null;
    }

    public final EditText getEt_multi_host() {
        EditText editText = this.et_multi_host;
        if (editText != null) {
            return editText;
        }
        o.o("et_multi_host");
        throw null;
    }

    public final EditText getEt_single_host() {
        EditText editText = this.et_single_host;
        if (editText != null) {
            return editText;
        }
        o.o("et_single_host");
        throw null;
    }

    public final MMDnsManager getManager() {
        return this.manager;
    }

    public final TextView getTv_multi_host_ret() {
        TextView textView = this.tv_multi_host_ret;
        if (textView != null) {
            return textView;
        }
        o.o("tv_multi_host_ret");
        throw null;
    }

    public final TextView getTv_single_host_ret() {
        TextView textView = this.tv_single_host_ret;
        if (textView != null) {
            return textView;
        }
        o.o("tv_single_host_ret");
        throw null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.shc) {
            onSetDebugIp();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.she) {
            onSingleHostTest();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.shd) {
            onMultiHostTest();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Mars2.getContext().addManager(MMDnsManager.class, this.manager);
        setContentView(R.layout.ebt);
        View viewFindViewById = findViewById(R.id.stw);
        o.f(viewFindViewById, "findViewById(...)");
        setEt_debug_ip((EditText) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.shc);
        o.f(viewFindViewById2, "findViewById(...)");
        setBt_deubg_ip((Button) viewFindViewById2);
        getBt_deubg_ip().setOnClickListener(this);
        View viewFindViewById3 = findViewById(R.id.sty);
        o.f(viewFindViewById3, "findViewById(...)");
        setEt_single_host((EditText) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.she);
        o.f(viewFindViewById4, "findViewById(...)");
        setBt_single_host((Button) viewFindViewById4);
        View viewFindViewById5 = findViewById(R.id.f43629u30);
        o.f(viewFindViewById5, "findViewById(...)");
        setTv_single_host_ret((TextView) viewFindViewById5);
        getBt_single_host().setOnClickListener(this);
        View viewFindViewById6 = findViewById(R.id.stx);
        o.f(viewFindViewById6, "findViewById(...)");
        setEt_multi_host((EditText) viewFindViewById6);
        View viewFindViewById7 = findViewById(R.id.shd);
        o.f(viewFindViewById7, "findViewById(...)");
        setBt_multi_host((Button) viewFindViewById7);
        View viewFindViewById8 = findViewById(R.id.u2t);
        o.f(viewFindViewById8, "findViewById(...)");
        setTv_multi_host_ret((TextView) viewFindViewById8);
        getBt_multi_host().setOnClickListener(this);
        super.onCreate(bundle);
    }

    public final void setBt_deubg_ip(Button button) {
        o.g(button, "<set-?>");
        this.bt_deubg_ip = button;
    }

    public final void setBt_multi_host(Button button) {
        o.g(button, "<set-?>");
        this.bt_multi_host = button;
    }

    public final void setBt_single_host(Button button) {
        o.g(button, "<set-?>");
        this.bt_single_host = button;
    }

    public final void setEt_debug_ip(EditText editText) {
        o.g(editText, "<set-?>");
        this.et_debug_ip = editText;
    }

    public final void setEt_multi_host(EditText editText) {
        o.g(editText, "<set-?>");
        this.et_multi_host = editText;
    }

    public final void setEt_single_host(EditText editText) {
        o.g(editText, "<set-?>");
        this.et_single_host = editText;
    }

    public final void setManager(MMDnsManager mMDnsManager) {
        o.g(mMDnsManager, "<set-?>");
        this.manager = mMDnsManager;
    }

    public final void setTv_multi_host_ret(TextView textView) {
        o.g(textView, "<set-?>");
        this.tv_multi_host_ret = textView;
    }

    public final void setTv_single_host_ret(TextView textView) {
        o.g(textView, "<set-?>");
        this.tv_single_host_ret = textView;
    }
}
