package s3;

import android.app.Person;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.core.graphics.drawable.IconCompat;
import java.io.FileNotFoundException;

/* loaded from: classes11.dex */
public abstract class n1 {
    public static p1 a(Person person) {
        IconCompat iconCompat;
        o1 o1Var = new o1();
        o1Var.f351636a = person.getName();
        IconCompat iconCompatE = null;
        if (person.getIcon() != null) {
            Icon icon = person.getIcon();
            PorterDuff.Mode mode = IconCompat.f6711k;
            icon.getClass();
            int iC = y3.e.c(icon);
            if (iC != 2) {
                if (iC == 4) {
                    Uri uriD = y3.e.d(icon);
                    uriD.getClass();
                    String string = uriD.toString();
                    string.getClass();
                    iconCompat = new IconCompat(4);
                    iconCompat.f6713b = string;
                } else if (iC != 6) {
                    iconCompatE = new IconCompat(-1);
                    iconCompatE.f6713b = icon;
                } else {
                    Uri uriD2 = y3.e.d(icon);
                    uriD2.getClass();
                    String string2 = uriD2.toString();
                    string2.getClass();
                    iconCompat = new IconCompat(6);
                    iconCompat.f6713b = string2;
                }
                iconCompatE = iconCompat;
            } else {
                iconCompatE = IconCompat.e(null, y3.e.b(icon), y3.e.a(icon));
            }
        }
        o1Var.f351637b = iconCompatE;
        o1Var.f351638c = person.getUri();
        o1Var.f351639d = person.getKey();
        o1Var.f351640e = person.isBot();
        o1Var.f351641f = person.isImportant();
        return new p1(o1Var);
    }

    public static Person b(p1 p1Var) throws FileNotFoundException {
        Person.Builder name = new Person.Builder().setName(p1Var.f351642a);
        Icon iconF = null;
        IconCompat iconCompat = p1Var.f351643b;
        if (iconCompat != null) {
            iconCompat.getClass();
            iconF = y3.e.f(iconCompat, null);
        }
        return name.setIcon(iconF).setUri(p1Var.f351644c).setKey(p1Var.f351645d).setBot(p1Var.f351646e).setImportant(p1Var.f351647f).build();
    }
}
