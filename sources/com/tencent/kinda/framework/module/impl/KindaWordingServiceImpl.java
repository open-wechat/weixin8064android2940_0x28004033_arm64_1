package com.tencent.kinda.framework.module.impl;

import android.content.Context;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.KWordingService;
import com.tencent.kinda.gen.Wording;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes10.dex */
public class KindaWordingServiceImpl implements KWordingService {
    @Override // com.tencent.kinda.gen.KWordingService
    public Wording getWording(String str, String str2) {
        String string = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        String string2 = "desc";
        Wording wording = new Wording(true, "entryTip", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "subTitle", "desc", "subDesc");
        Context context = KindaContext.get();
        if (str.equals("valid_date")) {
            if (context != null) {
                string = context.getString(R.string.khv);
                string2 = context.getString(R.string.khw);
            }
            return new Wording(true, "entryTip", string, "subTitle", string2, "subDesc");
        }
        if (str.equals("cvv")) {
            if (context != null) {
                string = context.getString(R.string.f46995bn0);
                string2 = context.getString(R.string.bmy);
            }
            return new Wording(true, "entryTip", string, "subTitle", string2, "subDesc");
        }
        if (str.equals("phone_number") || str.equals("sms")) {
            return wording;
        }
        str.equals("person");
        return wording;
    }
}
