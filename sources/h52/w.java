package h52;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import dl.ct;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;
import tw4.e1;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f259155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationResultEvent f259156e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, ScanTranslationResultEvent scanTranslationResultEvent) {
        super(0);
        this.f259155d = xVar;
        this.f259156e = scanTranslationResultEvent;
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = this.f259155d;
        int i16 = xVar.f259163g;
        ScanTranslationResultEvent scanTranslationResultEvent = this.f259156e;
        if (i16 == scanTranslationResultEvent.f52085g.f212513a) {
            xVar.c();
            ct ctVar = scanTranslationResultEvent.f52085g;
            boolean z16 = ctVar.f212515c;
            MMActivity mMActivity = xVar.f259157a;
            if (!z16) {
                e1.F(mMActivity, mMActivity.getString(R.string.iaw), "", false, null);
            } else if (w6.k(ctVar.f212516d)) {
                Intent intent = new Intent();
                intent.putExtra("original_file_path", xVar.f259164h);
                intent.putExtra("translate_source", ctVar.f212514b);
                intent.setClassName(mMActivity, "com.tencent.mm.plugin.scanner.ui.TranslationResultUI");
                MMActivity mMActivity2 = xVar.f259157a;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(mMActivity2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/menu/FinderCommentImageTransAndOcrLogic", "handleTranslationResultEvent", "(Lcom/tencent/mm/autogen/events/ScanTranslationResultEvent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                mMActivity2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(mMActivity2, "com/tencent/mm/plugin/finder/feed/ui/commentimage/menu/FinderCommentImageTransAndOcrLogic", "handleTranslationResultEvent", "(Lcom/tencent/mm/autogen/events/ScanTranslationResultEvent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                m2.s("FinderCommentImageTransAndOcrLogic", "trans result path %s not exist!", ctVar.f212516d);
            }
            xVar.f259163g = 0;
            xVar.f259164h = null;
        }
        return f0.f319900a;
    }
}
