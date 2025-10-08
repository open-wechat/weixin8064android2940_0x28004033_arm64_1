package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public abstract class ua {

    /* renamed from: a, reason: collision with root package name */
    public static com.tencent.mm.ui.widget.dialog.g0 f195245a;

    public static void a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("show_rating_preferences", 0);
        int i16 = sharedPreferences.getInt("show_rating_wait_days", 0);
        int i17 = sharedPreferences.getInt("show_rating_first_second_time", 0);
        f195245a = tw4.e1.J(context, false, context.getString(R.string.j57), "", context.getString(R.string.j56), context.getString(R.string.f48928j55), new sa(sharedPreferences, context, i17, i16), new ta(sharedPreferences, i17, i16));
    }

    public static void b(Context context, boolean z16) {
        String string;
        String string2;
        String string3;
        SharedPreferences sharedPreferences = context.getSharedPreferences("show_rating_preferences", 0);
        boolean z17 = sharedPreferences.getBoolean("show_rating_again", false);
        int i16 = sharedPreferences.getInt("show_rating_wait_days", 0);
        int i17 = sharedPreferences.getInt("show_rating_first_second_time", 0);
        if (z16) {
            string = context.getString(R.string.f48926j53);
            string2 = context.getString(R.string.f48925j52);
            string3 = context.getString(R.string.f48924j51);
        } else {
            string = context.getString(R.string.f48923j50);
            string2 = context.getString(R.string.j4z);
            string3 = context.getString(R.string.j4y);
        }
        f195245a = tw4.e1.J(context, false, string, "", string2, string3, new qa(sharedPreferences, context, z17, i17, i16), new ra(sharedPreferences, z17, i17, i16));
    }
}
