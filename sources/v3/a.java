package v3;

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import f4.h;
import java.util.Arrays;
import s3.m1;
import s3.p1;

/* loaded from: classes8.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final b f377982a;

    public a(Context context, ShortcutInfo shortcutInfo) {
        String string;
        b bVar = new b();
        this.f377982a = bVar;
        bVar.f377983a = context;
        bVar.f377984b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        bVar.f377985c = (Intent[]) Arrays.copyOf(intents, intents.length);
        shortcutInfo.getActivity();
        bVar.f377986d = shortcutInfo.getShortLabel();
        shortcutInfo.getLongLabel();
        shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        if (extras != null && extras.containsKey("extraPersonCount")) {
            int i16 = extras.getInt("extraPersonCount");
            p1[] p1VarArr = new p1[i16];
            int i17 = 0;
            while (i17 < i16) {
                StringBuilder sb6 = new StringBuilder("extraPerson_");
                int i18 = i17 + 1;
                sb6.append(i18);
                p1VarArr[i17] = m1.a(extras.getPersistableBundle(sb6.toString()));
                i17 = i18;
            }
        }
        b bVar2 = this.f377982a;
        shortcutInfo.getUserHandle();
        bVar2.getClass();
        b bVar3 = this.f377982a;
        shortcutInfo.getLastChangedTimestamp();
        bVar3.getClass();
        int i19 = Build.VERSION.SDK_INT;
        if (i19 >= 30) {
            b bVar4 = this.f377982a;
            shortcutInfo.isCached();
            bVar4.getClass();
        }
        b bVar5 = this.f377982a;
        shortcutInfo.isDynamic();
        bVar5.getClass();
        b bVar6 = this.f377982a;
        shortcutInfo.isPinned();
        bVar6.getClass();
        b bVar7 = this.f377982a;
        shortcutInfo.isDeclaredInManifest();
        bVar7.getClass();
        b bVar8 = this.f377982a;
        shortcutInfo.isImmutable();
        bVar8.getClass();
        b bVar9 = this.f377982a;
        shortcutInfo.isEnabled();
        bVar9.getClass();
        b bVar10 = this.f377982a;
        shortcutInfo.hasKeyFieldsOnly();
        bVar10.getClass();
        b bVar11 = this.f377982a;
        if (i19 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                if (TextUtils.isEmpty(string)) {
                    throw new IllegalArgumentException("id cannot be empty");
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    new LocusId(string);
                }
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            h.d(locusId, "locusId cannot be null");
            String id6 = locusId.getId();
            if (TextUtils.isEmpty(id6)) {
                throw new IllegalArgumentException("id cannot be empty");
            }
            if (TextUtils.isEmpty(id6)) {
                throw new IllegalArgumentException("id cannot be empty");
            }
            if (Build.VERSION.SDK_INT >= 29) {
                new LocusId(id6);
            }
        }
        bVar11.getClass();
        b bVar12 = this.f377982a;
        shortcutInfo.getRank();
        bVar12.getClass();
        b bVar13 = this.f377982a;
        shortcutInfo.getExtras();
        bVar13.getClass();
    }
}
